package irvine.oeis.a156;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A156260 Row sums of A156254.
 * @author Gregory Morse
 */
public class A156260 extends RowSumSequence {

  /** Construct the sequence. */
  public A156260() {
    super(1, new A156254());
  }
}
