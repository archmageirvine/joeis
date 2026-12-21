package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368434 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y|+|y-z| = k, where x,y,z are in {1,...,n}.
 * @author Gregory Morse
 */
public class A368434 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368434() {
    super(1, n -> new Integer[] {0, 2 * n - 2}, false, (p, q) -> true);
  }
}
