package irvine.oeis.a336;

import irvine.oeis.a002.A002895;
import irvine.oeis.gf.FactorialSquareTransform;

/**
 * A336637 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = exp(BesselI(0,2*sqrt(x))^4 - 1).
 * @author Gregory Morse
 */
public class A336637 extends FactorialSquareTransform {

  /** Construct the sequence. */
  public A336637() {
    super(new A002895(), true);
  }
}
