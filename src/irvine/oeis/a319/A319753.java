package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A319753
 * @author Gregory Morse
 */
public class A319753 extends EulerProductArray {

  /** Construct the sequence. */
  public A319753() {
    super(0, (k, j, r) -> Z.valueOf(k).pow(r).subtract(1));
  }
}
