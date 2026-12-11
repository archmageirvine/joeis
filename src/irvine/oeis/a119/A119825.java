package irvine.oeis.a119;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A119825 Triangle read by rows: T(n,k) is the number of ternary sequences of length n containing k subsequences 000 (consecutively; n,k&gt;=0).
 * @author Gregory Morse
 */
public class A119825 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A119825() {
    super(0, 0, 3, n -> Math.max(0, n - 2), "", "000");
  }
}
