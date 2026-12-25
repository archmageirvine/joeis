package irvine.oeis.a331;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Negabinary;
import irvine.oeis.FilterSequence;

/**
 * A331896 Positive numbers all of whose divisors are negabinary palindromes (A331891).
 * @author Gregory Morse
 */
public class A331896 extends FilterSequence {

  /** Construct the sequence. */
  public A331896() {
    super(new A331891(), n -> !n.isZero() && Arrays.stream(Jaguar.factor(n).divisors())
      .allMatch(v -> Predicates.PALINDROME.is(2, Negabinary.bits(v))));
  }
}
