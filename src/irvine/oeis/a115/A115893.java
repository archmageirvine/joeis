package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A115893 Numbers k such that sigma(k)*prime(k) is a palindrome.
 * @author Gregory Morse
 */
public class A115893 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A115893() {
    super(1, 1, new A000040(), (k, n) -> Predicates.PALINDROME.is(n.multiply(Functions.SIGMA.z(k))));
  }
}
