package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005384;

/**
 * A118571 Sophie Germain primes whose sum of digits is a prime.
 * @author Gregory Morse
 */
public class A118571 extends FilterSequence {

  /** Construct the sequence. */
  public A118571() {
    super(1, new A005384(), n -> Functions.DIGIT_SUM.z(n).isProbablePrime());
  }
}
