package irvine.oeis.a302;

import irvine.oeis.PartialSumSequence;

/**
 * A302869 Partial sums of A302842.
 * @author Gregory Morse
 */
public class A302869 extends PartialSumSequence {

  /** Construct the sequence. */
  public A302869() {
    super(0, new A302842());
  }
}
