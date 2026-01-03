package serverHTTPS.model;

public class HTTPRequestValidator {

    public static HTTPStatusCode validate(HTTPRequest req) {

        if (req == null)
            return HTTPStatusCode.STATUS_CODE_400;

        // Metodo
        if (req.getMethod() == null)
            return HTTPStatusCode.STATUS_CODE_400;

        if (!HTTPMethods.existMethod(req.getMethod()))
            return HTTPStatusCode.STATUS_CODE_405;

        // Path
        if (req.getPath() == null || !req.getPath().startsWith("/"))
            return HTTPStatusCode.STATUS_CODE_400;

      
        if (req.getHttpVersion() == null)
            return HTTPStatusCode.STATUS_CODE_400;

        if (!HTTPVersion.existHttpVersion(req.getHttpVersion()))
            return HTTPStatusCode.STATUS_CODE_505;

        
        if ("HTTP/1.1".equals(req.getHttpVersion())
                && !req.hasHeaders("Host"))
            return HTTPStatusCode.STATUS_CODE_400;

        

        return HTTPStatusCode.STATUS_CODE_200;
    }
}
