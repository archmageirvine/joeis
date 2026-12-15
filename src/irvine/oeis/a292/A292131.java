package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292131
 * @author Gregory Morse
 */
public class A292131 extends EulerProductArray {

  /** Construct the sequence. */
  public A292131() {
    super(0, (k, j, r) -> Z.valueOf(k).pow(r).negate());
  }
}
