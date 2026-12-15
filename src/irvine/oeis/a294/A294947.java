package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294947
 * @author Gregory Morse
 */
public class A294947 extends EulerProductArray {

  /** Construct the sequence. */
  public A294947() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(j * r + k - 1).negate());
  }
}
