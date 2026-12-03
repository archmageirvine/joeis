package irvine.oeis.a354;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * A354998 Smallest divisor d of n for which A344005(d) = A344005(n), where A344005(n) is the smallest positive integer m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A354998 extends A354991 {

  @Override
  protected Z term(final int n, final Z value) {
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (value.equals(witness(d.intValueExact()))) {
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
