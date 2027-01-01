package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A209870 Numbers n for which tau(n) = tau(n'), where tau is the number of divisors of n and n' the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A209870 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A209870() {
    super(1, 2, n -> Functions.SIGMA0.z(n).equals(Functions.SIGMA0.z(Functions.ARD.z(n))));
  }
}
