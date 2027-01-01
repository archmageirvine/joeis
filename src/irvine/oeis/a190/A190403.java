package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A190403 Number n for which sigma(n)=sigma(n'), where sigma is the sum of divisors and n' the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A190403 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A190403() {
    super(1, 2, n -> Functions.SIGMA1.z(n).equals(Functions.SIGMA1.z(Functions.ARD.z(n))));
  }
}
