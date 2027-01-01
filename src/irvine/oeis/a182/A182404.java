package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A182404 Numbers whose digit sum as well as sum of the squares of the digits is a prime.
 * @author Gregory Morse
 */
public class A182404 extends FilterSequence {

  /** Construct the sequence. */
  public A182404() {
    super(1, new A000027(), n -> Functions.DIGIT_SUM.z(n).isProbablePrime() && Functions.DIGIT_SUM_SQUARES.z(n).isProbablePrime());
  }
}
