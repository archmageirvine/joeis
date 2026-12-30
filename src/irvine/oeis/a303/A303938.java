package irvine.oeis.a303;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A303938 Row sums of A303638.
 * @author Gregory Morse
 */
public class A303938 extends RowSumSequence {

  /** Construct the sequence. */
  public A303938() {
    super(1, new A303638());
  }
}
