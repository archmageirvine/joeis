package irvine.oeis.a163;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A163113 Fibonacci numbers containing equal numbers of prime digits and nonprime digits.
 * @author Gregory Morse
 */
public class A163113 extends FilterSequence {

  /** Construct the sequence. */
  public A163113() {
    super(1, new A000045(), n -> {
      final String s = n.toString();
      return 2 * s.chars().filter(c -> Predicates.PRIME.is(c - '0')).count() == s.length();
    });
  }
}
