package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a052.A052382;

/**
 * A227948 Zeroless numbers n such that n + (product of digits of n) and n - (product of digits of n) are prime.
 * @author Gregory Morse
 */
public class A227948 extends FilterSequence {

  /** Construct the sequence. */
  public A227948() {
    super(1, new A052382(), n -> n.subtract(Functions.DIGIT_PRODUCT.z(n)).isProbablePrime() && n.add(Functions.DIGIT_PRODUCT.z(n)).isProbablePrime());
  }
}
