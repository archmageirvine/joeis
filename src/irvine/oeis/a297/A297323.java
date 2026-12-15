package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A297323
 * @author Gregory Morse
 */
public class A297323 extends EulerProductArray {

  /** Construct the sequence. */
  public A297323() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(r).multiply(-k));
  }
}
