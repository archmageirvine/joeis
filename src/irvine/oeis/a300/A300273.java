package irvine.oeis.a300;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A300273 Sorted list of Heinz numbers of collapsible integer partitions.
 * @author Gregory Morse
 */
public class A300273 extends FilterNumberSequence {

  private static boolean collapsible(final Z n) {
    if (n.isProbablePrime()) {
      return true;
    }
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      final long index = Functions.PRIME_PI.l(p);
      for (int k = 2; k <= fs.getExponent(p); ++k) {
        if (collapsible(n.divide(p.pow(k)).multiply(Functions.PRIME.z(index * k)))) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A300273() {
    super(1, 2, n -> collapsible(Z.valueOf(n)));
  }
}
