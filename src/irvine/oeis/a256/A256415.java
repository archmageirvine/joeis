package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256415 Positive integers with primes p replaced by 2p and also 3p replaced by 2p.
 * @author Gregory Morse
 */
public class A256415 extends LambdaSequence {

  static Z smooth(final Z t) {
    if (t.isProbablePrime()) {
      return t.multiply2();
    }
    return t.mod(3) == 0 && t.divide(3).isProbablePrime() ? t.divide(3).multiply2() : t;
  }

  /** Construct the sequence. */
  public A256415() {
    super(1, n -> smooth(Z.valueOf(n)));
  }
}
