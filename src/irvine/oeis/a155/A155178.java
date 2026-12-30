package irvine.oeis.a155;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155178 Numbers p of primitive Pythagorean triangles such that perimeters and products of 3 sides are Averages of twin prime pairs, q=p+1, a=q^2-p^2, c=q^2+p^2, b=2*p*q, ar=a*b/2; s=a+b+c, s-+1 are primes, pr=a*b*c, pr-+1 are primes.
 * @author Gregory Morse
 */
public class A155178 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A155178() {
    super(1, new A155180(), a -> a.divide2());
  }
}
