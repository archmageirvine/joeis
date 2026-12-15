package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A296067
 * @author Gregory Morse
 */
public class A296067 extends EulerProductArray {

  /** Construct the sequence. */
  public A296067() {
    super(0, (k, j, r) -> Z.valueOf(((j ^ r) & 1) == 0 ? k : -k));
  }
}
