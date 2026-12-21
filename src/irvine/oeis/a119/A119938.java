package irvine.oeis.a119;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A119938 Row sums of triangle A119937.
 * @author Gregory Morse
 */
public class A119938 extends RowSumSequence {

  /** Construct the sequence. */
  public A119938() {
    super(2, new A119937());
  }
}
