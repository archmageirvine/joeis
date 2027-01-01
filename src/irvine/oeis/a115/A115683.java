package irvine.oeis.a115;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A115683 Numbers that are the product of 2 palindromes greater than 1.
 * @author Gregory Morse
 */
public class A115683 extends FilterSequence {

  /** Construct the sequence. */
  public A115683() {
    super(1, new A000027(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && !d.equals(n) && Predicates.PALINDROME.is(d) && Predicates.PALINDROME.is(n.divide(d))) {
          return true;
        }
      }
      return false;
    });
  }
}
