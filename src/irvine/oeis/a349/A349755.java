package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;

/**
 * A349755 Numbers k for which the 3-adic valuations of k and sigma(k) are equal, and that also satisfy Euler's criterion for odd perfect numbers (see A228058).
 * @author Gregory Morse
 */
public class A349755 extends FilterSequence {

  /** Construct the sequence. */
  public A349755() {
    super(1, new A228058(), n -> Functions.VALUATION.i(n, 3) == Functions.VALUATION.i(Functions.SIGMA1.z(n), 3));
  }
}
