package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A177850 Smallest n-digit emirp with only nonprime digits.
 * @author Gregory Morse
 */
public class A177850 extends Sequence3 {

  private int mN = 1;

  @Override
  public Z next() {
    Z p = Z.TEN.pow(++mN);
    do {
      p = Functions.NEXT_PRIME.z(p);
    } while (p.toString().matches(".*[2357].*") || !Predicates.EMIRP.is(p));
    return p;
  }
}
