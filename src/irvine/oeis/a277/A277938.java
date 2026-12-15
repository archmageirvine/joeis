package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A277938
 * @author Gregory Morse
 */
public class A277938 extends EulerProductArray {

  /** Construct the sequence. */
  public A277938() {
    super(0, (k, j, r) -> Z.valueOf((r & 1) == 0 ? -j * k : j * k));
  }
}
