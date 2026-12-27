package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A117459 Indices associated with primes in A117458.
 * @author Gregory Morse
 */
public class A117459 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A117459() {
    super(0, 1, new A000040(), (n, p) -> {
      final long s = Functions.DIGIT_SUM.l(p);
      return Predicates.PRIME.is(s) && Functions.NEXT_PRIME.l(s) == Functions.DIGIT_SUM.l(n);
    });
  }
}
