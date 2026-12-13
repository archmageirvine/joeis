package irvine.oeis.a339;

import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a006.A006881;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;

/**
 * A339741 Products of distinct primes or squarefree semiprimes.
 * @author Sean A. Irvine
 */
public class A339741 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A339741() {
    super(1, new UnionSequence(new A000040(), new A006881()));
  }
}

