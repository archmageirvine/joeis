package irvine.oeis.a129;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A129717 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k 101's (n &gt;= 0, 0 &lt;= k &lt;= floor((n-1)/2)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A129717 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A129717() {
    super(0, 0, 2, n -> (n - 1) / 2, "00", "101");
  }
}
