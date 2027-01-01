package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A356742 Numbers k such that k and k+2 both have exactly 4 divisors.
 * @author Gregory Morse
 */
public class A356742 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A356742() {
    super(1, 1, n -> Functions.SIGMA0.i(n) == 4 && Functions.SIGMA0.i(n + 2) == 4);
  }
}
