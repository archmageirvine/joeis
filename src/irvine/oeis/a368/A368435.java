package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368435 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y|+|y-z|  = 2n-2-k, where x,y,z are in {1,...,n}.
 * @author Gregory Morse
 */
public class A368435 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368435() {
    super(1, n -> new Integer[] {0, 2 * n - 2}, true, (p, q) -> true);
  }
}
