package irvine.oeis.a054;

import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A054039 a(n)^2 is the least square to contain n different decimal digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A054039 extends FiniteSequence {

  protected A054039(final int start, final IntFunction<Z> function) {
    super(1, FINITE, new Z[0]);
    final Z[] first = new Z[10];
    int remaining = first.length;
    for (int k = start; remaining > 0; ++k) {
      final int index = Functions.DISTINCT_DIGIT_COUNT.i(function.apply(k)) - 1;
      if (first[index] == null) {
        first[index] = Z.valueOf(k);
        --remaining;
      }
    }
    for (final Z term : first) {
      add(term);
    }
  }

  /** Construct the sequence. */
  public A054039() {
    this(0, n -> Z.valueOf(n).square());
  }
}
