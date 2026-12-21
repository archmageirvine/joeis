package irvine.oeis.a368;

import irvine.oeis.triangle.TripleDistanceTable;

/**
 * A368519 Irregular triangular array T, read by rows: T(n,k) = number of sums |x-y|+|y-z| = k, where x,y,z are in {1,2,...,n} and x &lt;  z.
 * @author Gregory Morse
 */
public class A368519 extends TripleDistanceTable {

  /** Construct the sequence. */
  public A368519() {
    super(2, n -> new Integer[] {1, 2 * n - 3}, false, (p, q) -> p > q);
  }
}
