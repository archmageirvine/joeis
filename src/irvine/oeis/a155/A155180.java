package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A155180 Short leg A of primitive Pythagorean triangles such that perimeters and products of 3 sides are Averages of twin prime pairs, q=p+1, a=q^2-p^2, c=q^2+p^2, b=2*p*q, ar=a*b/2; s=a+b+c, s-+1 are primes, pr=a*b*c, pr-+1 are primes.
 * @author Gregory Morse
 */
public class A155180 extends FilterSequence {

  /** Construct the sequence. */
  public A155180() {
    super(1, new A155173(), a -> {
      final Z product = a.multiply(a.pow(4).subtract(1)).divide(4);
      return product.subtract(1).isProbablePrime() && product.add(1).isProbablePrime();
    });
  }
}
