package irvine.oeis.a098;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A098834 Palindromic Smith numbers.
 * @author Gregory Morse
 */
public class A098834 extends FilterSequence {

  /** Construct the sequence. */
  public A098834() {
    super(1, new A002113(), n -> n.signum() > 0 && Predicates.SMITH.is(n));
  }
}
