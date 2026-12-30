package irvine.oeis.a155;

import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155187 Prime numbers q of primitive Pythagorean triangles such that perimeters are averages of twin prime pairs, p+1=q(prime), a=q^2-p^2, c=q^2+p^2, b=2*p*q, ar=a*b/2; s=a+b+c, s-+1 are primes.
 * @author Gregory Morse
 */
public class A155187 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A155187() {
    super(new SimpleTransformSequence(1, new A155171(), p -> p.add(1)));
  }
}
