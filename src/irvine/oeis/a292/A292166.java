package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292166
 * @author Gregory Morse
 */
public class A292166 extends EulerProductArray {

  /** Construct the sequence. */
  public A292166() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * r).negate());
  }
}
