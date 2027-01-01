package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A214746 Numbers n such that (sum of the square of the decimal digits of n) + (product of the square of decimal digits of n) is prime.
 * @author Gregory Morse
 */
public class A214746 extends FilterSequence {

  /** Construct the sequence. */
  public A214746() {
    super(1, new A000027(), n -> Functions.DIGIT_SUM_SQUARES.z(n).add(Functions.DIGIT_PRODUCT.z(n).square()).isProbablePrime());
  }
}
