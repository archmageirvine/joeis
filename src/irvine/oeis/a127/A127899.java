package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A127899 Transform related to the harmonic series.
 * @author Gregory Morse
 */
public class A127899 extends LambdaTriangle {

  /** Construct the sequence. */
  public A127899() {
    super(1, 1, 1, (n, k) -> n.equals(k) ? Z.valueOf(n) : (k + 1 == n ? Z.valueOf(-n) : Z.ZERO));
  }
}
