package irvine.oeis.a368;

import irvine.oeis.triangle.LambdaTable;

/**
 * A368522 Triangular array T, read by rows: T(n,k) = number of sums |x-y| + |y-z| - |x-z| = 2n-2-k, where x,y,z are in {1,2,...,n}.
 * @author Gregory Morse
 */
public class A368522 extends LambdaTable {

  /** Construct the sequence. */
  public A368522() {
    super(1, 1, n -> new Integer[] {0, n - 1}, (n, k) -> A368521.count(n, n - 1 - k));
  }
}
