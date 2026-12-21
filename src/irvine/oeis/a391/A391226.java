package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A391226 Numbers k &gt; 1 such that the least prime index of k plus the greatest prime index of k is even.
 * @author Gregory Morse
 */
public class A391226 extends FilterSequence {

  /** Construct the sequence. */
  public A391226() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isEven() == Functions.PRIME_PI.z(Functions.GPF.z(k)).isEven());
  }
}
