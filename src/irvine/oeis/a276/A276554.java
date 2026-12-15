package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A276554
 * @author Gregory Morse
 */
public class A276554 extends EulerProductArray {

  /** Construct the sequence. */
  public A276554() {
    super(0, (k, j, r) -> Z.valueOf(-j * k));
  }
}
