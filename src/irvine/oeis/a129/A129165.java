package irvine.oeis.a129;

import irvine.oeis.triangle.SkewDyckFactorTriangle;

/**
 * A129165 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n and having k base pyramids.
 * @author Gregory Morse
 */
public class A129165 extends SkewDyckFactorTriangle {

  /** Construct the sequence. */
  public A129165() {
    super(0, n -> n, Factor.PYRAMID);
  }
}
