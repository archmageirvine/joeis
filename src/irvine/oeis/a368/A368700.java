package irvine.oeis.a368;

import irvine.oeis.PartialSumSequence;

/**
 * A368700 Partial sums of A368699.
 * @author Gregory Morse
 */
public class A368700 extends PartialSumSequence {

  /** Construct the sequence. */
  public A368700() {
    super(0, new A368699());
  }
}
