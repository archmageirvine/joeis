package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247322 Number of paths from (0,0) to the line x = n, each consisting of segments given by the vectors (1,1), (1,2), (1,-1), with vertices (i,k) satisfying 0 &lt;= k &lt;= 3.
 * @author Gregory Morse
 */
public class A247322 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247322() {
    super(3, 0, TOTAL, new int[] {1, 2, -1});
  }
}
