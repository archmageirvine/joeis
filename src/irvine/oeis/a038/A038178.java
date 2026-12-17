package irvine.oeis.a038;

import java.util.function.ToIntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A038178 Numbers k such that k = (sum of digits of k)^(number of digits of k).
 * @author Georg Fischer
 */
public class A038178 extends FiniteSequence {

  protected A038178(final int first, final ToIntFunction<Z> sum) {
    super(1, FINITE, new Z[0]);
    // A base of magnitude >= 10 gives too many digits. Stop when even 9^d is too short.
    for (int d = 1; Functions.DIGIT_LENGTH.i(Z.NINE.pow(d)) == d; ++d) {
      for (int b = first; b <= 9; ++b) {
        final Z t = Z.valueOf(b).pow(d);
        if (Functions.DIGIT_LENGTH.i(t) == d && Z.valueOf(sum.applyAsInt(t)).pow(d).equals(t)) {
          add(t);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A038178() {
    this(0, Functions.DIGIT_SUM::i);
  }
}
