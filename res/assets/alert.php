<?php
enum AlertType: string {
    case RED   = 'red';
    case GREEN = 'green';
    case YELLOW = 'yellow';

    public function getCssClass(): string {
        return match($this) {
            self::RED    => 'red',
            self::GREEN  => 'green',
            self::YELLOW => 'yellow',
        };
    }

    public function getIcon(): string {
        return match($this) {
            self::RED    => '<i class="ri-error-warning-line"></i>',
            self::GREEN  => '<i class="ri-checkbox-circle-line"></i>',
            self::YELLOW => '<i class="ri-close-circle-line"></i>',
        };
    }
}


?>


