package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A140174 Numbers k such that k = pi(k)*(sum of the digits of k).
 * @author Gregory Morse
 */
public class A140174 extends FilterSequence {

  /** Construct the sequence. */
  public A140174() {
    super(1, new A001477(), k -> Functions.PRIME_PI.z(k).multiply(Functions.DIGIT_SUM.z(k)).equals(k));
  }
}
