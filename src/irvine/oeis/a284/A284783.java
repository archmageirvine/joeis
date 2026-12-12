package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000005;

/**
 * A284783 Numbers k such that k and k + 5040 have the same number of divisors.
 * @author Gregory Morse
 */
public class A284783 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A284783() {
    super(1, 1, new A000005(), (k, v) -> v.equals(Functions.SIGMA0.z((long) k + 5040)));
  }
}
