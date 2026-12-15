package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A290307
 * @author Gregory Morse
 */
public class A290307 extends EulerProductArray {

  /** Construct the sequence. */
  public A290307() {
    super(1, (k, j, r) -> j % k == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? -1 : 1));
  }
}
