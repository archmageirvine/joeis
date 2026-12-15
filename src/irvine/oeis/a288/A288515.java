package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A288515
 * @author Gregory Morse
 */
public class A288515 extends EulerProductArray {

  /** Construct the sequence. */
  public A288515() {
    super(0, (k, j, r) -> (r & 1) == 0 ? Z.ZERO : Z.valueOf(2L * k));
  }
}
