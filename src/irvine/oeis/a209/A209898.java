package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209898 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having one or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209898 extends LambdaArray {

  /** Construct the sequence. */
  public A209898() {
    super(1, 1, 1, -1, (n, k) -> strip(n).add(strip(k)).subtract(5));
  }

  // Every valid array is 2-periodic in at least one direction. For a
  // two-row strip the column-pair graph consists of three loops and
  // two three-vertex stars. Counting their walks and using
  // inclusion-exclusion gives the published formula.
  private static Z strip(final int n) {
    return Z.ONE.shiftLeft(n / 2).multiply((n & 1) == 0 ? 6 : 8);
  }
}
