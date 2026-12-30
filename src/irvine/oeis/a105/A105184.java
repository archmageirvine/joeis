package irvine.oeis.a105;

import java.util.function.BiPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A105184 Primes that can be written as concatenation of two primes in decimal representation.
 * @author Gregory Morse
 */
public class A105184 extends FilterSequence {

  private static boolean accept(final Z p, final BiPredicate<Z, Z> test, final boolean allowZeros, final boolean unique) {
    boolean found = false;
    for (Z d = Z.TEN; d.compareTo(p) < 0; d = d.multiply(10)) {
      final Z[] qr = p.divideAndRemainder(d);
      if ((allowZeros || qr[1].multiply(10).compareTo(d) >= 0) && test.test(qr[0], qr[1])) {
        if (!unique) {
          return true;
        }
        if (found) {
          return false;
        }
        found = true;
      }
    }
    return found;
  }

  protected A105184(final BiPredicate<Z, Z> test, final boolean allowZeros, final boolean unique) {
    super(1, new A000040(), p -> accept(p, test, allowZeros, unique));
  }

  /** Construct the sequence. */
  public A105184() {
    this((x, y) -> Predicates.PRIME.is(x) && Predicates.PRIME.is(y), false, false);
  }
}
