package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005843;

/**
 * A351553
 * @author Gregory Morse
 */
public class A351553 extends FilterSequence {

  /** Construct the sequence. */
  public A351553() {
    super(1, new A005843().skip(), n -> A351555.violations(n) == 0);
  }
}
