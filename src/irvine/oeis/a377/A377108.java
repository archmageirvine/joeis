package irvine.oeis.a377;

/**
 * A377108 G.f.: Sum_{k&gt;=1} x^(8*k-1) * Product_{j=1..k-1} (1-x^(7*k+j-1))/(1-x^j).
 * @author Gregory Morse
 */
public class A377108 extends A377107 {

  /** Construct the sequence. */
  public A377108() {
    super(8);
  }
}
