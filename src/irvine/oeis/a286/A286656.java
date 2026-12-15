package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A286656
 * @author Gregory Morse
 */
public class A286656 extends EulerProductArray {

  /** Construct the sequence. */
  public A286656() {
    super(1, (k, j, r) -> j % k == 0 ? Z.ZERO : Z.NEG_ONE);
  }
}
