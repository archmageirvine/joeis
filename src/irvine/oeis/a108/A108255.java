package irvine.oeis.a108;

import irvine.math.z.Z;

/**
 * A108255 Primes p such that little googol + p is prime.
 * @author Gregory Morse
 */
public class A108255 extends A108250 {

  /** Construct the sequence. */
  public A108255() {
    super(Z.ONE.shiftLeft(100), false);
  }
}
