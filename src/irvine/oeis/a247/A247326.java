package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247326 Number of paths from (0,0) to (n,3), with vertices (i,k) satisfying 0 &lt;= k &lt;= 3, consisting of segments given by the vectors (1,1), (1,2), (1,-1).
 * @author Gregory Morse
 */
public class A247326 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247326() {
    super(3, 0, 3, new int[] {1, 2, -1});
  }
}
