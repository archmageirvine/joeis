package irvine.oeis.a118;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A118357 Triangle read by rows: T(n,k) is the number of ternary sequences of length n containing k subsequences 00 (n&gt;=0, 0&lt;=k&lt;=max(0,n-1)).
 * @author Gregory Morse
 */
public class A118357 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A118357() {
    super(0, 0, 3, n -> Math.max(0, n - 1), "", "00");
  }
}
