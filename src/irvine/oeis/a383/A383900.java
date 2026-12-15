package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A383900
 * @author Gregory Morse
 */
public class A383900 extends EulerProductArray {

  /** Construct the sequence. */
  public A383900() {
    super(0, (k, j, r) -> j == 1 && (r & 1) != 0 ? powerSum(k, r).multiply2() : Z.ZERO);
  }
}
