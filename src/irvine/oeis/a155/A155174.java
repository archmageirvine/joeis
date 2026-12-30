package irvine.oeis.a155;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155174 Long leg B of primitive Pythagorean triangles such that perimeters are Averages of twin prime pairs, q=p+1, a=q^2-p^2, c=q^2+p^2, b=2*p*q, s=a+b+c, s-+1 are primes.
 * @author Gregory Morse
 */
public class A155174 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A155174() {
    super(1, new A155173(), a -> a.square().divide2());
  }
}
