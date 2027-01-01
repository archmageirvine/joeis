package irvine.oeis.a334;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A334528 Palindromic numbers that are also Niven numbers and Smith numbers.
 * @author Gregory Morse
 */
public class A334528 extends FilterSequence {

  /** Construct the sequence. */
  public A334528() {
    super(1, new A002113(), n -> n.signum() > 0 && Predicates.HARSHAD.is(n) && Predicates.SMITH.is(n));
  }
}
