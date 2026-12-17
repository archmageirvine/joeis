package irvine.oeis.a056;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A056759 The 17 prime powers k = p^w such that d(p^w)^3 &gt; p^w where d = A000005().
 * @author Georg Fischer
 */
public class A056759 extends FiniteSequence {

  private static TreeSet<Z> values(final int exponent, final boolean strict) {
    final TreeSet<Z> terms = new TreeSet<>();
    // (e+1)^(exponent/e) decreases, so once 2^e fails no larger exponent works.
    for (int e = 1; ; ++e) {
      final Z bound = Z.valueOf(e + 1).pow(exponent).subtract(strict ? 1 : 0);
      if (Z.ONE.shiftLeft(e).compareTo(bound) > 0) {
        return terms;
      }
      for (Z p = Z.TWO; p.pow(e).compareTo(bound) <= 0; p = Functions.NEXT_PRIME.z(p)) {
        terms.add(p.pow(e));
      }
    }
  }

  /**
   * Construct the sequence.
   * @param exponent power of the divisor count
   * @param strict whether equality is excluded
   */
  protected A056759(final int exponent, final boolean strict) {
    super(1, FINITE, values(exponent, strict));
  }

  /** Construct the sequence. */
  public A056759() {
    this(3, true);
  }
}
