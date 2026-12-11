package irvine.oeis.a143;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A143361 Triangle read by rows: T(n,k) is the number of 010-avoiding binary words of length n containing k 00 subwords (0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A143361 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A143361() {
    super(1, 1, 2, n -> n - 1, "010", "00");
  }
}
