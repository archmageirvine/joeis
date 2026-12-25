package irvine.oeis.a118;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A118390 Triangle read by rows: T(n,k) is the number of binary sequences of length n containing k subsequences 000 (n, k &gt;= 0).
 * @author Gregory Morse
 */
public class A118390 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A118390() {
    super(0, 0, 2, n -> Math.max(0, n - 2), "", "000");
  }
}
