package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a052.A052382;

/**
 * A256115 Zeroless numbers n whose digit product squared is equal to the digit product of n^2.
 * @author Gregory Morse
 */
public class A256115 extends FilterSequence {

  /** Construct the sequence. */
  public A256115() {
    super(1, new A052382(), n -> Functions.DIGIT_PRODUCT.z(n).square().equals(Functions.DIGIT_PRODUCT.z(n.square())));
  }
}
