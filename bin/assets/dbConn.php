<?php
class Database{
    private static $instanceDatabase = null;
    private $hostName = "192.168.1.11:6767";
    private $dbName = "AstroChat";
    private $dbUser = "astrochat_user";
    private $dbPassword = "mia_password";

    private function __construct(){}

    public static function getInstance(){
        if(self::$instanceDatabase == null){
            self::$instanceDatabase = new Database();

        }

        return self::$instanceDatabase;
    }



   

    public function getConnection(){
        return new mysqli($this->hostName, $this->dbUser, $this->dbPassword, $this->dbName);
    }
}
?>