package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A212127 Numbers n whose arithmetic derivative equals the sum of its proper divisors.
 * @author Gregory Morse
 */
public class A212127 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A212127() {
    super(1, 1, n -> Functions.SIGMA1.z(n).subtract(n).equals(Functions.ARD.z(n)));
  }
}
