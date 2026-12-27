package irvine.oeis.a358;

import irvine.oeis.a357.A357498;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A358435 Row sums of the triangular array A357498.
 * @author Gregory Morse
 */
public class A358435 extends RowSumSequence {

  /** Construct the sequence. */
  public A358435() {
    super(1, new A357498());
  }
}
