package irvine.oeis.a336;

import irvine.oeis.a000.A000275;
import irvine.oeis.gf.FactorialSquareTransform;

/**
 * A336609 Sum_{n&gt;=0} a(n) * x^n / (n!)^2 = exp(1 / BesselJ(0,2*sqrt(x)) - 1).
 * @author Gregory Morse
 */
public class A336609 extends FactorialSquareTransform {

  /** Construct the sequence. */
  public A336609() {
    super(new A000275(), true);
  }
}
