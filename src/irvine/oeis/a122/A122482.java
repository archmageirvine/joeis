package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A122482 Primes p such that 1 + 4p + 12p^2 is prime.
 * @author Gregory Morse
 */
public class A122482 extends FilterSequence {

  /** Construct the sequence. */
  public A122482() {
    super(1, new A000040(), k -> Z.valueOf(1).add(k.multiply(4)).add(k.square().multiply(12)).isPrime());
  }
}
