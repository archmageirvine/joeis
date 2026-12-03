package irvine.oeis.a118;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A118036 Row sums of triangle A118032, where the matrix square of A118032 forms a diagonal bisection of A118032.
 * @author Gregory Morse
 */
public class A118036 extends RowSumSequence {

  /** Construct the sequence. */
  public A118036() {
    super(new A118032());
  }
}
