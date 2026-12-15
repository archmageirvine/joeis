package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294580
 * @author Gregory Morse
 */
public class A294580 extends EulerProductArray {

  /** Construct the sequence. */
  public A294580() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * r + 1).negate());
  }
}
