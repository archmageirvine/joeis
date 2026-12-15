package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292133
 * @author Gregory Morse
 */
public class A292133 extends EulerProductArray {

  /** Construct the sequence. */
  public A292133() {
    super(0, (k, j, r) -> Z.valueOf(-k).pow(r));
  }
}
