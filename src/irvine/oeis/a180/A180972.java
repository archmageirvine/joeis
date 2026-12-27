package irvine.oeis.a180;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A180972 Numbers n such that 8^9 + n^2 is a square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A180972 extends FiniteSequence {

  private static TreeSet<Z> solutions(final int k) {
    final Z m = Z.valueOf(k).pow(k + 1);
    final TreeSet<Z> res = new TreeSet<>();
    // (x - n)(x + n) = m, with both factors of the same parity.
    for (final Z d : Jaguar.factor(m).divisors()) {
      final Z difference = m.divide(d).subtract(d);
      if (difference.signum() >= 0 && difference.isEven()) {
        res.add(difference.divide2());
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param k base of the added power
   */
  protected A180972(final int k) {
    super(1, FINITE, solutions(k));
  }

  /** Construct the sequence. */
  public A180972() {
    this(8);
  }
}
