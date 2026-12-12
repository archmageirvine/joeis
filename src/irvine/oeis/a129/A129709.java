package irvine.oeis.a129;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A129709 Triangle read by rows: T(n,k) is the number of Fibonacci binary words of length n and having k 011 subwords (0&lt;=k&lt;=floor(n/3)). A Fibonacci binary word is a binary word having no 00 subword.
 * @author Gregory Morse
 */
public class A129709 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A129709() {
    super(0, 0, 2, n -> n / 3, "00", "011");
  }
}
