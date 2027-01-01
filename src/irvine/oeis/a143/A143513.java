package irvine.oeis.a143;

import irvine.oeis.a051.A051037;

/**
 * A143513 Numbers of the form 2^a * 3^b * 5^c * 17^d * 257^e * 65537^f; products of 2 and the Fermat primes.
 * @author Gregory Morse
 */
public class A143513 extends A051037 {

  /** Construct the sequence. */
  public A143513() {
    super(new int[] {2, 3, 5, 17, 257, 65537});
  }
}
