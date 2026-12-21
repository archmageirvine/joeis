package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368437 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y| + |y-z| = 2n+1-k, where (x,y,z) is a permutation of three distinct numbers taken from {0,1,...,n}, for n &gt;= 2, k &gt;= 2.
 * @author Gregory Morse
 */
public class A368437 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368437() {
    super(3, n -> new Integer[] {2, 2 * n - 3}, true, (p, q) -> p != 0 && q != 0 && !p.equals(q));
  }
}
