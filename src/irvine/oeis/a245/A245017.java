package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A245017 Numbers k such that (product of digits of k) + 1 and (product of digits of k)^2 + 1 are both prime.
 * @author Gregory Morse
 */
public class A245017 extends FilterSequence {

  /** Construct the sequence. */
  public A245017() {
    super(1, new A000027(), n -> Functions.DIGIT_PRODUCT.z(n).add(1).isProbablePrime() && Functions.DIGIT_PRODUCT.z(n).square().add(1).isProbablePrime());
  }
}
