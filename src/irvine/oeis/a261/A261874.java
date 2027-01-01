package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A261874 Numbers n such that the sum of digits of n is divisible by at least one prime divisor of n.
 * @author Gregory Morse
 */
public class A261874 extends FilterSequence {

  /** Construct the sequence. */
  public A261874() {
    super(1, new A000027(), n -> n.gcd(Functions.DIGIT_SUM.z(n)).compareTo(Z.ONE) > 0);
  }
}
