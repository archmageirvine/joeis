package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294758
 * @author Gregory Morse
 */
public class A294758 extends EulerProductArray {

  /** Construct the sequence. */
  public A294758() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * j * r));
  }
}
