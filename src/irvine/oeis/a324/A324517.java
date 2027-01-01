package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A324517 Numbers &gt; 1 where the maximum prime index equals the number of prime factors minus the number of distinct prime factors.
 * @author Gregory Morse
 */
public class A324517 extends FilterSequence {

  /** Construct the sequence. */
  public A324517() {
    super(1, new A000027().skip(1), k -> Functions.PRIME_PI.z(Functions.GPF.z(k)).equals(Functions.BIG_OMEGA.z(k).subtract(Functions.OMEGA.z(k))));
  }
}
