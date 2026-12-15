package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286950
 * @author Gregory Morse
 */
public class A286950 extends EulerProductArray {

  /** Construct the sequence. */
  public A286950() {
    super(0, (k, j, r) -> Z.valueOf(k != 0 && j % k == 0 ? k - 1 : -1));
  }
}
