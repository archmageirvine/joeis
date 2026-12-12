package irvine.oeis.a129;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A129719 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k 0's in odd positions (0 &lt;= k &lt;= ceiling(n/2)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A129719 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A129719() {
    super(0, 0, 2, n -> (n + 1) / 2, n -> (n & 1) == 1, "", "00", "0");
  }
}
