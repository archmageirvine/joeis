package irvine.oeis.a129;

import irvine.oeis.a048.A048594;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A129841 Antidiagonal sums of triangle T defined in A048594: T(j,k) = k! * Stirling1(j,k), 1&lt;= k &lt;= j.
 * @author Gregory Morse
 */
public class A129841 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A129841() {
    super(1, new A048594());
  }
}
