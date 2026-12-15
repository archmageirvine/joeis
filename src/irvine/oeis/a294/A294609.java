package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A294609
 * @author Gregory Morse
 */
public class A294609 extends EulerProductArray {

  /** Construct the sequence. */
  public A294609() {
    super(0, (k, j, r) -> Z.valueOf(j).pow(k * j + r));
  }
}
