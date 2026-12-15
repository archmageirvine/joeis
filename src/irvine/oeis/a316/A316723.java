package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A316723
 * @author Gregory Morse
 */
public class A316723 extends EulerProductArray {

  /** Construct the sequence. */
  public A316723() {
    super(0, (k, j, r) -> j <= k && (r & 1) != 0 ? Z.TWO : Z.ZERO);
  }
}
