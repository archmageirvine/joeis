package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286957
 * @author Gregory Morse
 */
public class A286957 extends EulerProductArray {

  /** Construct the sequence. */
  public A286957() {
    super(0, (k, j, r) -> Z.valueOf(-k).pow(r).negate());
  }
}
