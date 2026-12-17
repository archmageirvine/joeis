package irvine.oeis.a261;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A261245 The 21 palindromic divisors of the palindrome 12345678987654321.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A261245 extends FiniteSequence {

  /** Construct the sequence. */
  public A261245() {
    super(1, FINITE, new Z[0]);
    for (final Z d : Jaguar.factor(12345678987654321L).divisorsSorted()) {
      if (Predicates.PALINDROME.is(d)) {
        add(d);
      }
    }
  }
}
