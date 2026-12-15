package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294756
 * @author Gregory Morse
 */
public class A294756 extends EulerProductArray {

  /** Construct the sequence. */
  public A294756() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * j * (r + 1)));
  }
}
