package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A324571 Numbers whose ordered prime signature is equal to the set of distinct prime indices in decreasing order.
 * @author Gregory Morse
 */
public class A324571 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A324571() {
    super(1, 1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final Z[] p = fs.toZArray();
      for (int k = 0; k < p.length; ++k) {
        if (fs.getExponent(p[k]) != Functions.PRIME_PI.l(p[p.length - 1 - k])) {
          return false;
        }
      }
      return true;
    });
  }
}
