package Basics;

public class Child extends Parent{

	
		@Override
		public void nokia() {
			System.out.println("nokia");
		}
        @Override
		public void royal() {
			System.out.println("royal");
		}
        public void house() {
    		System.out.println("nokia");
    	}
        public static void main(String[] args) {
    		// TODO Auto-generated method stub
        	
        	Parent p = new Child();
	}

}
