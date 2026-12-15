package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292068
 * @author Gregory Morse
 */
public class A292068 extends EulerProductArray {

  /** Construct the sequence. */
  public A292068() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k).negate().pow(r));
  }
}
