package irvine.oeis.a265;

import irvine.oeis.a263.A263273;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A265345 Square array A(row,col): For row=0, A(0,col) = A265341(col), for row &gt; 0, A(row,col) = A265342(A(row-1,col)).
 * @author Gregory Morse
 */
public class A265345 extends SquareAntidiagonalArray {

  // The ternary reversal is an involution, so consecutive reversals cancel.
  private static final A263273 REVERSE = new A263273();

  /** Construct the sequence. */
  public A265345() {
    super(1, (r, c) -> REVERSE.a(REVERSE.a(c - 1L).multiply2().add(1).shiftLeft(r - 1)));
  }
}
