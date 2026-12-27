package irvine.oeis.a156;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A156119 Primes formed by rearranging five consecutive decimal digits (avoiding leading 0).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A156119 extends FiniteSequence {

  private static boolean consecutive(final int n) {
    final int mask = Functions.SYNDROME.i(n);
    return (mask >>> Integer.numberOfTrailingZeros(mask)) == 31;
  }

  /** Construct the sequence. */
  public A156119() {
    super(1, FINITE, IntStream.range(10000, 100000).filter(A156119::consecutive).filter(Predicates.PRIME::is).toArray());
  }
}
