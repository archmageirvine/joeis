package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A289522
 * @author Gregory Morse
 */
public class A289522 extends EulerProductArray {

  /** Construct the sequence. */
  public A289522() {
    super(0, (k, j, r) -> (j & r & 1) == 0 ? Z.ZERO : Z.valueOf(2L * k));
  }
}
