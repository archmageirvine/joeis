package irvine.oeis.a115;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A115744 Triangular numbers that are the product of 2 palindromes greater than 1.
 * @author Gregory Morse
 */
public class A115744 extends FilterSequence {

  /** Construct the sequence. */
  public A115744() {
    super(1, new A000217(), n -> {
      if (n.compareTo(Z.ONE) <= 0) {
        return false;
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && !d.equals(n) && Predicates.PALINDROME.is(d) && Predicates.PALINDROME.is(n.divide(d))) {
          return true;
        }
      }
      return false;
    });
  }
}
