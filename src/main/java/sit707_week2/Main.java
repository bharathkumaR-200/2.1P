package sit707_week2;

public class Main 
{
    public static void main( String[] args )
    {
        // Officeworks
        SeleniumOperations.officeworks_registration_page(
            "https://www.officeworks.com.au/app/identity/create-account"
        );

        SeleniumOperations.target_registration_page(
                "https://auth.target.com.au/login?state=hKFo2SBrekZERDJOYXJ3bWpwMjFCNENreVRBbW9aZFZodG1Nd6FupWxvZ2luo3RpZNkgX0RpQTROOGJOck9xR0ZFSkRoZjhaQU5IX0hRb1d2RVWjY2lk2SBYajVuQ1dsaEdiMHJGcFhuazh0VWVRZDVYS01NdjZUVA&client=Xj5nCWlhGb0rFpXnk8tUeQd5XKMMv6TT&protocol=oauth2&redirect_uri=https%3A%2F%2Fwww.target.com.au%2Fauth%2Fcallback&audience=https%3A%2F%2Ftarget.com.au%2Fapi&scope=openid%20email%20offline_access&response_type=code&login_location=https%3A%2F%2Fwww.target.com.au%2Fcustomer%2Faccount%2Fcreate%2F"
        );
    }
}