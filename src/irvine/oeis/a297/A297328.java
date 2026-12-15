package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A297328
 * @author Gregory Morse
 */
public class A297328 extends EulerProductArray {

  /** Construct the sequence. */
  public A297328() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(r).multiply(k));
  }
}
