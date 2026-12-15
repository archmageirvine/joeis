package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A302233
 * @author Gregory Morse
 */
public class A302233 extends EulerProductArray {

  /** Construct the sequence. */
  public A302233() {
    super(1, (k, j, r) -> j % k == 0 ? Z.ZERO : Z.valueOf((r & 1) == 0 ? 1 : -1));
  }
}
