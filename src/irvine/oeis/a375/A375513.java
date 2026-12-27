package irvine.oeis.a375;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A375513 Irregular triangle read by rows in which row n lists the iterates of the sigma_0(x) map starting at n, until a fixed point is reached, where sigma_0(x) is the number-of-divisors function (A000005).
 * @author Gregory Morse
 */
public class A375513 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A375513() {
    super(1, 1, DivisorCompanionRows::tauOrbit);
  }
}
