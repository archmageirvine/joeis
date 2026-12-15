package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294583
 * @author Gregory Morse
 */
public class A294583 extends EulerProductArray {

  /** Construct the sequence. */
  public A294583() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * (r + 1)).negate());
  }
}
