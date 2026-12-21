package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368436 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y|+|y-z| = k, where (x,y,z) is a permutation of three distinct numbers x,y,z taken from {0,1,...,n}, for n &gt;= 2, k &gt;= 2.
 * @author Gregory Morse
 */
public class A368436 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368436() {
    super(3, n -> new Integer[] {2, 2 * n - 3}, false, (p, q) -> p != 0 && q != 0 && !p.equals(q));
  }
}
