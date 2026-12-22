package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A209871 Quasi-Niven (or Quasi-Harshad) numbers: numbers that divided by the sum of their digits leave 1 as remainder.
 * @author Gregory Morse
 */
public class A209871 extends FilterSequence {

  /** Construct the sequence. */
  public A209871() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.mod(Functions.DIGIT_SUM.z(10, n)).equals(Z.valueOf(1)));
  }
}
