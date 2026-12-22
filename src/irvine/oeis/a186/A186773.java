package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A186773 Odd numbers whose decimal digits sum to a prime.
 * @author Gregory Morse
 */
public class A186773 extends FilterSequence {

  /** Construct the sequence. */
  public A186773() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(3)), n -> Functions.DIGIT_SUM.z(10, n).isProbablePrime());
  }
}
