package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292193
 * @author Gregory Morse
 */
public class A292193 extends EulerProductArray {

  /** Construct the sequence. */
  public A292193() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * r));
  }
}
