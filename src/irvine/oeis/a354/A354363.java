package irvine.oeis.a354;

import irvine.oeis.a353.A353783;

/**
 * A354363 a(n) = LCM_{p^e||n} (q^(e+1)-1)/(q-1), when n = Product_{p^e||n}, with each p^e the maximal power of prime p that divides n, and q = nextPrime(p).
 * @author Gregory Morse
 */
public class A354363 extends A353783 {

  /** Construct the sequence. */
  public A354363() {
    super(true);
  }
}
