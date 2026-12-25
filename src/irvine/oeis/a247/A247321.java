package irvine.oeis.a247;

import irvine.oeis.recur.StripWalkSequence;

/**
 * A247321 Rectangular array read upwards by columns: T = T(n,k) = number of paths from (0,0) to (n,k), where 0 &lt;= k &lt;= 3, consisting of segments given by the vectors (1,1), (1,2), (1,-1).
 * @author Gregory Morse
 */
public class A247321 extends StripWalkSequence {

  /** Construct the sequence. */
  public A247321() {
    super(3, 0, ALL_ENDPOINTS, new int[] {1, 2, -1});
  }
}
