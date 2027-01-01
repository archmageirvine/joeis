package irvine.oeis.a340;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a062.A062687;

/**
 * A340252 Numbers whose pairwise products of divisors are all palindromic.
 * @author Gregory Morse
 */
public class A340252 extends FilterSequence {

  /** Construct the sequence. */
  public A340252() {
    super(1, new A062687(), n -> {
      if (!n.isProbablePrime()) {
        final Z[] d = Jaguar.factor(n).divisors();
        for (int i = 0; i < d.length; ++i) {
          for (int j = 0; j < i; ++j) {
            if (!Predicates.PALINDROME.is(d[i].multiply(d[j]))) {
              return false;
            }
          }
        }
      }
      return true;
    });
  }
}
