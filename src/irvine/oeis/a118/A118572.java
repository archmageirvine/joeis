package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005384;

/**
 * A118572 Sophie Germain primes for which the product of the digits is square.
 * @author Gregory Morse
 */
public class A118572 extends FilterSequence {

  /** Construct the sequence. */
  public A118572() {
    super(1, new A005384(), n -> Functions.DIGIT_PRODUCT.z(n).isSquare());
  }
}
