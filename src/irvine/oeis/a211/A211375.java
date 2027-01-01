package irvine.oeis.a211;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A211375 Semiprimes that have both prime digits (2,3,5,7) and nonprime digits (1,4,6,8,9), without digits "0".
 * @author Gregory Morse
 */
public class A211375 extends FilterSequence {

  /** Construct the sequence. */
  public A211375() {
    super(1, new A001358(), n -> {
      final String s = n.toString();
      return s.indexOf('0') < 0 && s.chars().anyMatch(c -> Predicates.PRIME.is(c - '0'))
        && s.chars().anyMatch(c -> !Predicates.PRIME.is(c - '0'));
    });
  }
}
