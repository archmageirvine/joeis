package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A117050 Primes of the form 22*(n^2)+1 for which the sum of the digits is also of the form 22*(n^2)+1.
 * @author Gregory Morse
 */
public class A117050 extends FilterSequence {

  /** Construct the sequence. */
  public A117050() {
    super(1, new SimpleTransformSequence(new A000290(), k -> k.multiply(22).add(1)), n -> {
      final long s = Functions.DIGIT_SUM.l(n) - 1;
      return s > 0 && s % 22 == 0 && Predicates.SQUARE.is(s / 22) && n.isProbablePrime();
    });
  }
}
