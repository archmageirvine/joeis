package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A263811 Numbers k such that k = tau(k) * phi(k-1) + 1.
 * @author Gregory Morse
 */
public class A263811 extends FilterSequence {

  /** Construct the sequence. */
  public A263811() {
    super(1, new A000027().skip(1), k -> Functions.SIGMA0.z(k).multiply(Functions.PHI.z(k.subtract(1))).equals(k.subtract(1)));
  }
}
