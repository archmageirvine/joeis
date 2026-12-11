package irvine.oeis.a129;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A129721 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k 0's in even positions (0&lt;=k&lt;=floor(n/2)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A129721 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A129721() {
    super(0, 0, 2, n -> n / 2, n -> (n & 1) == 0, "", "00", "0");
  }
}
