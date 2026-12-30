package irvine.oeis.a305;

import irvine.oeis.a064.A064989;

/**
 * A305294 Prime shift towards smaller primes, conjugated by the EKG-permutation: a(n) = A064664(A064989(A064413(n))).
 * @author Gregory Morse
 */
public class A305294 extends A305293 {

  /** Construct the sequence. */
  public A305294() {
    super(new A064989());
  }
}
