package irvine.oeis.a273;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A273288 Largest prime not exceeding the median of all prime divisors of n counted with multiplicity.
 * @author Gregory Morse
 */
public class A273288 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param upper choose the least prime at or above the median
   */
  protected A273288(final boolean upper) {
    super(2, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      final int size = (int) fs.bigOmega();
      final Z[] factors = new Z[size];
      int i = 0;
      for (final Z p : fs.toZArray()) {
        for (int k = 0; k < fs.getExponent(p); ++k) {
          factors[i++] = p;
        }
      }
      final Z twice = factors[(size - 1) / 2].add(factors[size / 2]);
      return upper ? Functions.NEXT_PRIME.z(twice.subtract(1).divide2()) : Functions.PREV_PRIME.z(twice.divide2().add(1));
    });
  }

  /** Construct the sequence. */
  public A273288() {
    this(false);
  }
}
