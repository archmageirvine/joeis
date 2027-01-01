package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A129916 Numbers k such that adding the product of the digits of k to the product of k and the sum of its digits yields a prime.
 * @author Gregory Morse
 */
public class A129916 extends FilterSequence {

  /** Construct the sequence. */
  public A129916() {
    super(1, new A000027(), n -> n.multiply(Functions.DIGIT_SUM.z(n)).add(Functions.DIGIT_PRODUCT.z(n)).isProbablePrime());
  }
}
