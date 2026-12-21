package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368608 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y| + |y-z| = k, where x,y,z are in {1,2,...,n} and x != y and y &lt;= z.
 * @author Gregory Morse
 */
public class A368608 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368608() {
    super(2, n -> new Integer[] {1, 2 * n - 2}, false, (p, q) -> p != 0 && q <= 0);
  }
}
