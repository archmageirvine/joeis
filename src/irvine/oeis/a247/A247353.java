package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247353 Number of paths from (0,1) to the line x = n, each consisting of segments given by the vectors (1,1), (1,2), (1,-1), with vertices (i,k) satisfying 0 &lt;= k &lt;= 3.
 * @author Gregory Morse
 */
public class A247353 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247353() {
    super(3, 1, TOTAL, new int[] {1, 2, -1});
  }
}
