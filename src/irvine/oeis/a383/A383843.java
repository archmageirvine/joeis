package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A383843
 * @author Gregory Morse
 */
public class A383843 extends EulerProductArray {

  /** Construct the sequence. */
  public A383843() {
    super(0, (k, j, r) -> j == 1 ? powerSum(k, r).multiply2() : Z.ZERO);
  }
}
