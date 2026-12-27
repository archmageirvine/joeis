package irvine.oeis.a226;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a219.A219661;

/**
 * A226061 Partial sums of A219661.
 * @author Gregory Morse
 */
public class A226061 extends PrependSequence {

  /** Construct the sequence. */
  public A226061() {
    super(1, new PartialSumSequence(new A219661()), 0);
  }
}
