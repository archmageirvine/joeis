package irvine.oeis.a155;

/**
 * A155812 Triangle, read by rows, where g.f.: A(x,y) = exp( Sum_{n&gt;=1} (3^n + y)^n * x^n/n ) is a power series in x and y with integer coefficients.
 * @author Gregory Morse
 */
public class A155812 extends A155810 {

  /** Construct the sequence. */
  public A155812() {
    super(3);
  }
}
