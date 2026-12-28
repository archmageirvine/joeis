package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A087969 Integers m such that gcd(2^m+1, m^2) is not a square.
 * @author Sean A. Irvine
 */
public class A087969 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A087969() {
    super(1, 1, n -> !Predicates.SQUARE.is(Functions.GCD.z(Z.TWO.pow(n).add(1), Z.valueOf(n).square())));
  }
}
