package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A383818
 * @author Gregory Morse
 */
public class A383818 extends EulerProductArray {

  /** Construct the sequence. */
  public A383818() {
    super(0, (k, j, r) -> j == 1 ? ((r & 1) == 0 ? Z.ZERO : powerSum(k - 1, r).multiply2()).add(Z.valueOf(k).pow(r)) : Z.ZERO);
  }
}
