package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336430 Number of partitions of n into two positive integer parts that have the same number of decimal digits.
 * @author Gregory Morse
 */
public class A336430 extends LambdaSequence {

  /** Construct the sequence. */
  public A336430() {
    super(1, n -> Integers.SINGLETON.sum(1, n / 2, k -> Functions.DIGIT_LENGTH.i(k) == Functions.DIGIT_LENGTH.i(n - k) ? Z.ONE : Z.ZERO));
  }
}
