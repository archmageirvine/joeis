package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247355 Number of paths from (0,1) to (n,2), with vertices (i,k) satisfying 0 &lt;= k &lt;= 3, consisting of segments given by the vectors (1,1), (1,2), (1,-1).
 * @author Gregory Morse
 */
public class A247355 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247355() {
    super(3, 1, 2, new int[] {1, 2, -1});
  }
}
