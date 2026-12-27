package irvine.oeis.a278;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A278514 Partial sums of A278513.
 * @author Gregory Morse
 */
public class A278514 extends PrependSequence {

  /** Construct the sequence. */
  public A278514() {
    super(0, new PartialSumSequence(new A278513()), 0);
  }
}
