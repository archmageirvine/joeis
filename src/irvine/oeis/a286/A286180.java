package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286180
 * @author Gregory Morse
 */
public class A286180 extends EulerProductArray {

  /** Construct the sequence. */
  public A286180() {
    super(0, (k, j, r) -> Z.valueOf(((r & 1) == 0 ? -k : k) - ((j & 1) == 0 ? k : 0)));
  }
}
