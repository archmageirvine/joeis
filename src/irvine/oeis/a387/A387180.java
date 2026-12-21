package irvine.oeis.a387;

import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A387180 Numbers of which it is not possible to choose a different constant integer partition of each prime index.
 * @author Gregory Morse
 */
public class A387180 extends FilterSequence {

  static boolean choosable(final Z n, final Function<Z, Z> choices) {
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      // Only equal parts can have the same partition.
      final int e = fs.getExponent(p);
      if (e > 1 && choices.apply(p).compareTo(Z.valueOf(e)) < 0) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A387180() {
    super(1, new A000027(), n -> !choosable(n, p -> Functions.SIGMA0.z(Functions.PRIME_PI.z(p))));
  }
}
