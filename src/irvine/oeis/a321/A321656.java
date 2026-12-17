package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321656 Fibonacci numbers with distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A321656 extends FiniteSequence {

  /** Construct the sequence. */
  public A321656() {
    super(1, FINITE, new Z[0]);
    add(Z.ZERO);
    for (int k = 2; ; ++k) {
      final Z f = Functions.FIBONACCI.z(k);
      final int len = Functions.DIGIT_LENGTH.i(f);
      if (len > 10) {
        break;
      }
      if (Functions.DISTINCT_DIGIT_COUNT.i(f) == len) {
        add(f);
      }
    }
  }
}
