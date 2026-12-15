package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294587
 * @author Gregory Morse
 */
public class A294587 extends EulerProductArray {

  /** Construct the sequence. */
  public A294587() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k + r).negate());
  }
}
