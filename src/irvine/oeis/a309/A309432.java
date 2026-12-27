package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309432 Number of distinct digits in decimal representation of n^2.
 * @author Gregory Morse
 */
public class A309432 extends LambdaSequence {

  /** Construct the sequence. */
  public A309432() {
    super(0, n -> Functions.DISTINCT_DIGIT_COUNT.z(10, Z.valueOf(n).square()));
  }
}
