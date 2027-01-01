package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A353126 Numbers k such that k = PrimePi(k * digsum(k)).
 * @author Gregory Morse
 */
public class A353126 extends FilterSequence {

  /** Construct the sequence. */
  public A353126() {
    super(1, new A000027(), k -> Functions.PRIME_PI.z(k.multiply(Functions.DIGIT_SUM.z(k))).equals(k));
  }
}
