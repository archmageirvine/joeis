package irvine.oeis.a240;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a086.A086505;

/**
 * A240994 Partial sums of A086505.
 * @author Gregory Morse
 */
public class A240994 extends PartialSumSequence {

  /** Construct the sequence. */
  public A240994() {
    super(2, new A086505());
    next();
  }
}
