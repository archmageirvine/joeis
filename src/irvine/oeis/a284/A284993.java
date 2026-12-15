package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A284993
 * @author Gregory Morse
 */
public class A284993 extends EulerProductArray {

  /** Construct the sequence. */
  public A284993() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k).multiply((r & 1) == 0 ? 1 : -1));
  }
}
