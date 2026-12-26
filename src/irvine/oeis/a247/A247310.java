package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247310 Rectangular array read upwards by columns: T = T(n,k) = number of paths from (0,1) to (n,k), where 0 &lt;= k &lt;= 2, consisting of segments given by the vectors (1,1), (1,2), (1,-1), (1,-2), where no segment is followed by a segment in the same direction.
 * @author Gregory Morse
 */
public class A247310 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247310() {
    super(2, 0, ALL_ENDPOINTS, new int[] {1, 2}, new int[] {-1, -2});
  }
}
