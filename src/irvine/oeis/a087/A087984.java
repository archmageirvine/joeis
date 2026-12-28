package irvine.oeis.a087;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a011.A011539;

/**
 * A087984 9-ish numbers (A011539) which are not lunar primes (A087097).
 * @author Sean A. Irvine
 */
public class A087984 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A087984() {
    super(1, new A011539(), new A087097());
  }
}

