package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294585
 * @author Gregory Morse
 */
public class A294585 extends EulerProductArray {

  /** Construct the sequence. */
  public A294585() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * (r + 1)));
  }
}
