package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A181683 Numbers n such that the sum of the square of digits of n^n is a prime.
 * @author Gregory Morse
 */
public class A181683 extends FilterSequence {

  /** Construct the sequence. */
  public A181683() {
    super(1, new A000027(), n -> Functions.DIGIT_SUM_SQUARES.z(n.pow(n.longValueExact())).isProbablePrime());
  }
}
