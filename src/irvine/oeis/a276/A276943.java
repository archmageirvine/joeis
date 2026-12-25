package irvine.oeis.a276;

import irvine.oeis.triangle.IteratedDispersion;

/**
 * A276943 Square array A(row,col) read by antidiagonals: A(1,col) = A276155(col), and for row &gt; 1, A(row,col) = A276154(A(row-1,col)); Dispersion of primorial base left shift A276154 (array transposed).
 * @author Gregory Morse
 */
public class A276943 extends IteratedDispersion {

  /** Construct the sequence. */
  public A276943() {
    super(IteratedDispersion::primorialShift, true);
  }
}
