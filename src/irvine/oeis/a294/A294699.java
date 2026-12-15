package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294699
 * @author Gregory Morse
 */
public class A294699 extends EulerProductArray {

  /** Construct the sequence. */
  public A294699() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * j * (r + 1)).negate());
  }
}
