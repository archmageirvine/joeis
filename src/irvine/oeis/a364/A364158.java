package irvine.oeis.a364;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A364158 Numbers whose multiset of prime factors has low (i.e. least) co-mode 2.
 * @author Gregory Morse
 */
public class A364158 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A364158() {
    super(1, 1, n -> {
      if (n == 1) {
        return true;
      }
      final FactorSequence fs = Jaguar.factor(n);
      return fs.getExponent(Z.TWO) == fs.minExponent();
    });
  }
}
