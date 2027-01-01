package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.PartialSumProductPeaks;

/**
 * A369775 Maximal coefficient of (1 + x^2) * (1 + x^2 + x^3) * (1 + x^2 + x^3 + x^5) * ... * (1 + x^2 + ... + x^prime(n)).
 * @author Gregory Morse
 */
public class A369775 extends PartialSumProductPeaks {

  /** Construct the sequence. */
  public A369775() {
    super(0, 1, Functions.PRIME::i, k -> 1);
  }
}
