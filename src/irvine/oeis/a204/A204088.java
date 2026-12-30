package irvine.oeis.a204;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A204088 Row sums of A204087.
 * @author Gregory Morse
 */
public class A204088 extends RowSumSequence {

  /** Construct the sequence. */
  public A204088() {
    super(0, new A204087());
  }
}
