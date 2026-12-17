package irvine.oeis.a059;

import java.util.function.LongUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A059930 Numbers n such that n and n^2 combined use different digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A059930 extends FiniteSequence {

  protected A059930(final LongUnaryOperator left, final LongUnaryOperator right) {
    super(1, FINITE, new Z[0]);
    for (long k = 1; ; ++k) {
      final long x = left.applyAsLong(k);
      final long y = right.applyAsLong(k);
      final int len = Functions.DIGIT_LENGTH.i(x) + Functions.DIGIT_LENGTH.i(y);
      if (len > 10) {
        break;
      }
      if (Integer.bitCount(Functions.SYNDROME.i(x) | Functions.SYNDROME.i(y)) == len) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A059930() {
    this(n -> n, n -> n * n);
  }
}
