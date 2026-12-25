package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247354 Number of paths from (0,1) to (n,0), with vertices (i,k) satisfying 0 &lt;= k &lt;= 3, consisting of segments given by the vectors (1,1), (1,2), (1,-1).
 * @author Gregory Morse
 */
public class A247354 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247354() {
    super(3, 1, 0, new int[] {1, 2, -1});
  }
}
