package irvine.oeis.a155;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155177 Area ar/6 (divided by 6) of primitive Pythagorean triangles such that perimeters are Averages of twin prime pairs, q=p+1, a=q^2-p^2, c=q^2+p^2, b=2*p*q, ar=a*b/2; s=a+b+c, s-+1 are primes.
 * @author Gregory Morse
 */
public class A155177 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A155177() {
    super(1, new A155173(), a -> a.multiply(a.square().subtract(1)).divide(24));
  }
}
