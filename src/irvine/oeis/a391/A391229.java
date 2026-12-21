package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A391229 Numbers k &gt; 1 such that the least prime index of k and the greatest prime index of k are not both odd (equivalently, their product is even).
 * @author Gregory Morse
 */
public class A391229 extends FilterSequence {

  /** Construct the sequence. */
  public A391229() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isEven() || Functions.PRIME_PI.z(Functions.GPF.z(k)).isEven());
  }
}
