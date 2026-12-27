package irvine.oeis.a397;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A397602 Row sums of A397603.
 * @author Gregory Morse
 */
public class A397602 extends RowSumSequence {

  /** Construct the sequence. */
  public A397602() {
    super(0, new A397603());
  }
}
