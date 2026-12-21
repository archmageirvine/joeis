package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368158 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y| + |y-z| = k, where x,y,z are in {1,2,...,n} and x &lt;= y.
 * @author Gregory Morse
 */
public class A368158 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368158() {
    super(2, n -> new Integer[] {0, 2 * n - 2}, false, (p, q) -> p >= 0);
  }
}
