package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A279928
 * @author Gregory Morse
 */
public class A279928 extends EulerProductArray {

  /** Construct the sequence. */
  public A279928() {
    super(0, (k, j, r) -> Z.valueOf((r & 1) == 0 ? j * k : -j * k));
  }
}
