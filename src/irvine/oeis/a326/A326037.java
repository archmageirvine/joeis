package irvine.oeis.a326;

import java.util.NavigableSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.BoundedHeinzSequence;

/**
 * A326037 Heinz numbers of uniform perfect integer partitions.
 * @author Gregory Morse
 */
public class A326037 extends BoundedHeinzSequence {

  @Override
  protected void collect(final Z lower, final Z upper, final NavigableSet<Z> results) {
    if (lower.isZero()) {
      results.add(Z.ONE);
    }
    // Equal multiplicity e forces consecutive part values 1, e+1,
    // (e+1)^2, ... if each partial sum is to occur exactly once.
    for (int e = 1; e < upper.bitLength(); ++e) {
      Z n = Z.ONE;
      for (long place = 1; ; place = Math.multiplyExact(place, e + 1L)) {
        if (n.multiply(Z.valueOf(place).add(1).pow(e)).compareTo(upper) > 0) {
          break;
        }
        n = n.multiply(Functions.PRIME.z(place).pow(e));
        if (n.compareTo(upper) > 0) {
          break;
        }
        if (n.compareTo(lower) > 0) {
          results.add(n);
        }
      }
    }
  }
}
