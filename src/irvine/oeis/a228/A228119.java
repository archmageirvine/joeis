package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A228119 Numbers n such that n * (product of digits of n) + 1 is prime.
 * @author Gregory Morse
 */
public class A228119 extends FilterSequence {

  /** Construct the sequence. */
  public A228119() {
    super(1, new A000027(), n -> n.multiply(Functions.DIGIT_PRODUCT.z(n)).add(1).isProbablePrime());
  }
}
