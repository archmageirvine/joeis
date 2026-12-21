package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128749 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n having k ascents of length 1.
 * @author Gregory Morse
 */
public class A128749 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128749() {
    super(0, 0, n -> n, 2, (h, w, k) -> w.endsWith("UD") && !w.equals("UUD") ? k + 1 : k);
  }
}
