package irvine.oeis.a309;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.oeis.FiniteSequence;

/**
 * A309017 Numbers that divide the sum of the digits of their cubes.
 * @author Georg Fischer
 */
public class A309017 extends FiniteSequence {

  /** Construct the sequence. */
  public A309017() {
    // For d digits, n <= 27d, so d <= 2.
    super(1, FINITE, IntStream.rangeClosed(1, 54).filter(n -> Functions.DIGIT_SUM.i(n * n * n) % n == 0).toArray());
  }
}
