package irvine.oeis.a109;

import irvine.oeis.a108.A108998;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A109000 Antidiagonal sums of square array A108998, in which row n equals the coordination sequence of B_n lattice.
 * @author Gregory Morse
 */
public class A109000 extends RowSumSequence {

  /** Construct the sequence. */
  public A109000() {
    super(new A108998());
  }
}
