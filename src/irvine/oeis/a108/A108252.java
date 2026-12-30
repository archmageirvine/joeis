package irvine.oeis.a108;

import irvine.math.z.Z;

/**
 * A108252 Primes p such that googol - p is prime.
 * @author Gregory Morse
 */
public class A108252 extends A108250 {

  /** Construct the sequence. */
  public A108252() {
    super(Z.TEN.pow(100), true);
  }
}
