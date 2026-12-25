package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247051 Rectangular array read upwards by columns: T = T(n,k) = number of paths from (0,2) to (n,k), where 0 &lt;= k &lt;= 2, consisting of segments given by the vectors (1,1), (1,2), (1,-1).
 * @author Gregory Morse
 */
public class A247051 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247051() {
    super(2, 2, ALL_ENDPOINTS, new int[] {1, 2, -1});
  }
}
