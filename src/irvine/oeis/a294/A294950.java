package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294950
 * @author Gregory Morse
 */
public class A294950 extends EulerProductArray {

  /** Construct the sequence. */
  public A294950() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * j * r + 1));
  }
}
