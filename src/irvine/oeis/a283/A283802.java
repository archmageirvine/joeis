package irvine.oeis.a283;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.prime.LargePrimePredicate;

/**
 * A283802 Numbers k such that the concatenation of the first k odd composite numbers is a prime.
 * @author Georg Fischer
 */
public class A283802 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A283802() {
    super(1, 1, new A283801(), new LargePrimePredicate());
  }
}
