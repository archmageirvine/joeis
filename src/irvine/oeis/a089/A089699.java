package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A089699 Numbers n with property that n + 1 as well as the (product of digits of n) + 1 are primes.
 * @author Gregory Morse
 */
public class A089699 extends FilterSequence {

  /** Construct the sequence. */
  public A089699() {
    super(1, new A000027(), n -> n.add(1).isProbablePrime() && Functions.DIGIT_PRODUCT.z(n).add(1).isProbablePrime());
  }
}
