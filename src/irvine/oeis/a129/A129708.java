package irvine.oeis.a129;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A129708 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k 010 subwords (n&gt;=0, 0&lt;=k&lt;=floor((n-1)/2)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A129708 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A129708() {
    super(0, 0, 2, n -> (n - 1) / 2, "00", "010");
  }
}
