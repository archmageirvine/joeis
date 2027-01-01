package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A129917 Numbers k such that adding the sum of the digits of k to the product of k and the product of its digits yields a prime.
 * @author Gregory Morse
 */
public class A129917 extends FilterSequence {

  /** Construct the sequence. */
  public A129917() {
    super(1, new A000027(), k -> k.multiply(Functions.DIGIT_PRODUCT.z(k)).add(Functions.DIGIT_SUM.z(k)).isProbablePrime());
  }
}
