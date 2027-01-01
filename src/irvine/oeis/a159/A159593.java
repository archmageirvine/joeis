package irvine.oeis.a159;



/**
 * A159593 G.f.: A(x) = exp( Sum_{n&gt;=1} A(3^n*x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A159593 extends A159592 {

  /** Construct the sequence. */
  public A159593() {
    super(3, false);
  }
}
