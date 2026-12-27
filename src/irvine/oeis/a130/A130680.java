package irvine.oeis.a130;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A130680 Numbers n such that n = (a_1 + a_2 + ... + a_p)*(a_1^3 + a_2^3 + ... + a_p^3), where n has the decimal expansion a_1a_2...a_p.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A130680 extends FiniteSequence {

  /** Construct the sequence. */
  public A130680() {
    // For d digits the product is at most 9^4*d^2, too small for d >= 7.
    super(1, FINITE, IntStream.rangeClosed(1, 6561 * 36).filter(n -> Functions.DIGIT_SUM.i(n) * Functions.DIGIT_SUM_CUBES.i(n) == n).toArray());
  }
}
