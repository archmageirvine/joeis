package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A128717 Primes that yield another prime if one adds either the sum of its digits or the product of its digits.
 * @author Gregory Morse
 */
public class A128717 extends FilterSequence {

  /** Construct the sequence. */
  public A128717() {
    super(1, new A000040(), n -> n.add(Functions.DIGIT_SUM.z(n)).isProbablePrime() && n.add(Functions.DIGIT_PRODUCT.z(n)).isProbablePrime());
  }
}
