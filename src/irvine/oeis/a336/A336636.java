package irvine.oeis.a336;

import irvine.oeis.a002.A002893;
import irvine.oeis.gf.FactorialSquareTransform;

/**
 * A336636 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = exp(BesselI(0,2*sqrt(x))^3 - 1).
 * @author Gregory Morse
 */
public class A336636 extends FactorialSquareTransform {

  /** Construct the sequence. */
  public A336636() {
    super(new A002893(), true);
  }
}
