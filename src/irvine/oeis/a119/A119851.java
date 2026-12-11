package irvine.oeis.a119;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A119851 Triangle read by rows: T(n,k) is the number of ternary words of length n containing k 012's (n &gt;= 0, 0 &lt;= k &lt;= floor(n/3)).
 * @author Gregory Morse
 */
public class A119851 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A119851() {
    super(0, 0, 3, n -> n / 3, "", "012");
  }
}
