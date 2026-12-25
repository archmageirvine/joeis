package irvine.oeis.a276;

import irvine.oeis.triangle.Transpose;

/**
 * A276953 Square array A(row,col) read by antidiagonals: A(1,col) = A273670(col-1), and for row &gt; 1, A(row,col) = A153880(A(row-1,col)); Dispersion of factorial base shift A153880 (array transposed).
 * @author Gregory Morse
 */
public class A276953 extends Transpose {

  /** Construct the sequence. */
  public A276953() {
    super(1, new A276955());
  }
}
