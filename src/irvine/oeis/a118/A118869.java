package irvine.oeis.a118;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A118869 Triangle read by rows: T(n,k) is the number of binary sequences of length n containing k subsequences 0101 (n,k&gt;=0).
 * @author Gregory Morse
 */
public class A118869 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A118869() {
    super(0, 0, 2, n -> Math.max(0, (n - 2) / 2), "", "0101");
  }
}
