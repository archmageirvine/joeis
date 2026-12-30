package irvine.oeis.a262;

import irvine.math.z.Z;

/**
 * A262728 (2,3,5,7)-primes (see comments for precise definition).
 * @author Gregory Morse
 */
public class A262728 extends A262727 {

  /** Construct the sequence. */
  public A262728() {
    super(p -> new Z(p.toString(2), 7).isProbablePrime());
  }
}
