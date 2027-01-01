package irvine.oeis.a334;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A334391 Numbers whose only palindromic divisor is 1.
 * @author Gregory Morse
 */
public class A334391 extends FilterSequence {

  /** Construct the sequence. */
  public A334391() {
    super(1, new A000027(), n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.isOne() && Predicates.PALINDROME.is(d)) {
          return false;
        }
      }
      return true;
    });
  }
}
