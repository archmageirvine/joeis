package irvine.oeis.a155;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155171 Numbers p such that if q = p+1 then (a = q^2-p^2, b = 2*p*q, c = q^2 + p^2) is a primitive Pythagorean triple with s-1 and s+1 primes, where s = a+b+c.
 * @author Gregory Morse
 */
public class A155171 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A155171() {
    super(1, new A155173(), a -> a.divide2());
  }
}
