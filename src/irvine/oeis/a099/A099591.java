package irvine.oeis.a099;

import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002377;

/**
 * A099591 Numbers that are the sum of no fewer than 17 biquadrates (4th powers).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099591 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param accept condition on the minimum number of biquadrates
   */
  protected A099591(final IntPredicate accept) {
    super(1, FINITE, new Z[0]);
    final A002377 minimum = new A002377();
    // Every larger integer is a sum of at most 16 biquadrates (Deshouillers et al.).
    for (int k = 1; k <= 13792; ++k) {
      if (accept.test(minimum.next().intValueExact())) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A099591() {
    this(k -> k >= 17);
  }
}
