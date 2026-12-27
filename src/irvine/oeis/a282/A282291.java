package irvine.oeis.a282;

import irvine.math.z.Z;
import irvine.oeis.GreedyDivisorWalk;

/**
 * A282291 Lexicographically earliest sequence of distinct terms such that every pair of consecutive terms contains a term that is a unitary divisor of the other term.
 * @author Gregory Morse
 */
public class A282291 extends GreedyDivisorWalk {

  /** Construct the sequence. */
  public A282291() {
    super(true);
  }

  @Override
  protected Z select(final Z n) {
    final Z d = least(n);
    if (!d.isZero()) {
      return d;
    }
    for (long k = 2; ; ++k) {
      if (n.gcd(k).isOne() && !used(n.multiply(k))) {
        return n.multiply(k);
      }
    }
  }
}
