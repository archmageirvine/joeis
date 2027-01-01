package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A386832 Triangle read by rows: T(n,k) is the number of the sets of partitions of n with length k grouped by largest part.
 * @author Gregory Morse
 */
public class A386832 extends Triangle {

  /** Construct the sequence. */
  public A386832() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Every maximum from ceil((n+1)/(k+1)) through n-k+1 occurs.
    return Z.valueOf(n - k + 1 - n / (k + 1));
  }
}
