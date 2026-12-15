package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A296068
 * @author Gregory Morse
 */
public class A296068 extends EulerProductArray {

  /** Construct the sequence. */
  public A296068() {
    super(0, (k, j, r) -> Z.valueOf((j & 1) == 0 && (r & 1) == 0 ? -k : k));
  }
}
