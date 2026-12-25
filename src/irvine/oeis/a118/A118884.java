package irvine.oeis.a118;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A118884 Triangle read by rows: T(n,k) is the number of binary sequences of length n containing k subsequences 0011 (n,k&gt;=0).
 * @author Gregory Morse
 */
public class A118884 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A118884() {
    super(0, 0, 2, n -> Math.max(0, (n - 0) / 4), "", "0011");
  }
}
