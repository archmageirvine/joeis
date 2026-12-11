package irvine.oeis.a129;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A129718 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k runs of 1's (n &gt;= 0, 0 &lt;= k &lt;= floor((n+1)/2)). A Fibonacci binary word is a binary word having no 00 subword. A run of 1's is a maximal subword of the form 11..1.
 * @author Gregory Morse
 */
public class A129718 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A129718() {
    super(0, 0, 2, n -> (n + 1) / 2, n -> true, "X", "00", "01", "X1");
  }
}
