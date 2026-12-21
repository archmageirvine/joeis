package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368606 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y| + |y-z| = k, where x,y,z are in {1,2,...,n} and x &lt;= y and y &gt;= z.
 * @author Gregory Morse
 */
public class A368606 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368606() {
    super(1, n -> new Integer[] {0, 2 * n - 2}, false, (p, q) -> p >= 0 && q >= 0);
  }
}
