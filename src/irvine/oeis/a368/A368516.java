package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368516 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y|+|y-z| = k, where x,y,z are in {1,2,...,n} and x != y and y != z.
 * @author Gregory Morse
 */
public class A368516 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368516() {
    super(2, n -> new Integer[] {2, 2 * n - 2}, false, (p, q) -> p != 0 && q != 0);
  }
}
