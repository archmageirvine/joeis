package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A292189
 * @author Gregory Morse
 */
public class A292189 extends EulerProductArray {

  /** Construct the sequence. */
  public A292189() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k).negate().pow(r).negate());
  }
}
