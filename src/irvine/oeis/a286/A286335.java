package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286335
 * @author Gregory Morse
 */
public class A286335 extends EulerProductArray {

  /** Construct the sequence. */
  public A286335() {
    super(0, (k, j, r) -> Z.valueOf((r & 1) == 0 ? -k : k));
  }
}
