package irvine.oeis.a161;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A161347 Numbers which are equal to the product of their digits plus the sum of the cubes of their own digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A161347 extends FiniteSequence {

  /** Construct the sequence. */
  public A161347() {
    // From six digits on, a leading digit d gives at most d*9^(n-1) + 729*n < d*10^(n-1).
    super(1, FINITE, IntStream.range(1, 100000)
      .filter(k -> k == Functions.DIGIT_PRODUCT.l(k) + Functions.DIGIT_SUM_CUBES.l(k)).toArray());
  }
}
