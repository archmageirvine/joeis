package irvine.oeis.a299;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A299762 Irregular triangle T(n,k) read by rows in which row n lists the positive integers whose sum of divisors is n, or 0 if no such integer exists.
 * @author Gregory Morse
 */
public class A299762 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A299762() {
    super(1, 1, n -> sigmaPreimages(n, false));
  }
}
