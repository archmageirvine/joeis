package irvine.oeis.a117;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A117428 Row sums of triangle A117427.
 * @author Gregory Morse
 */
public class A117428 extends RowSumSequence {

  /** Construct the sequence. */
  public A117428() {
    super(new A117427());
  }
}
