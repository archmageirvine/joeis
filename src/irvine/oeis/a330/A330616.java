package irvine.oeis.a330;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002113;

/**
 * A330616 Palindromes that are the product of 2 non-palindromic numbers.
 * @author Gregory Morse
 */
public class A330616 extends FilterSequence {

  /** Construct the sequence. */
  public A330616() {
    super(1, new A002113(), n -> {
      if (n.isZero()) {
        return false;
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!Predicates.PALINDROME.is(d) && !Predicates.PALINDROME.is(n.divide(d))) {
          return true;
        }
      }
      return false;
    });
  }
}
