package irvine.oeis.a130;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A130138 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k 1011's (n&gt;=0, 0&lt;=k&lt;=floor((n-1)/3)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A130138 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A130138() {
    super(0, 0, 2, n -> (n - 1) / 3, "00", "1011");
  }
}
