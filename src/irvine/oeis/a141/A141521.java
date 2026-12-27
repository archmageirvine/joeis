package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.a124.A124673;

/**
 * A141521 Primes with a prime number of digits, all of which are distinct primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A141521 extends A124673 {

  /** Construct the sequence. */
  public A141521() {
    super(0b10101100, n -> n >= 10 && n < 1000 && Z.valueOf(n).isProbablePrime());
  }
}
