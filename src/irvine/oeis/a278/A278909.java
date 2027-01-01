package irvine.oeis.a278;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A278909 Binary Smith numbers: composite numbers n such that sum of bits of n = sum of bits of prime factors of n (counted with multiplicity).
 * @author Gregory Morse
 */
public class A278909 extends FilterSequence {

  /**
   * Construct the sequence.
   * @param distinct count each prime only once
   */
  protected A278909(final boolean distinct) {
    super(1, new A000027(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      if (fs.bigOmega() < 2) {
        return false;
      }
      int weight = 0;
      for (final Z p : fs.toZArray()) {
        weight += p.bitCount() * (distinct ? 1 : fs.getExponent(p));
      }
      return weight == n.bitCount();
    });
  }

  /** Construct the sequence. */
  public A278909() {
    this(false);
  }
}
