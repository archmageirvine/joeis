package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182591 Number of prime factors of form cn+1 for numbers 3^n-1.
 * @author Gregory Morse
 */
public class A182591 extends LambdaSequence {

  /**
   * Count prime factors congruent to 1 modulo n, with multiplicity.
   * @param base base of the power
   * @param delta addend
   */
  protected A182591(final int base, final int delta) {
    super(2, n -> {
      final FactorSequence fs = Jaguar.factor(Z.valueOf(base).pow(n).add(delta));
      long count = 0;
      for (final Z p : fs.toZArray()) {
        if (p.mod(n) == 1) {
          count += fs.getExponent(p);
        }
      }
      return Z.valueOf(count);
    });
  }

  /** Construct the sequence. */
  public A182591() {
    this(3, -1);
  }
}
