package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A155173 Short leg A of primitive Pythagorean triangles such that perimeter s is average of twin prime pairs, q=p+1, A=q^2-p^2, C=q^2+p^2, B=2*p*q, s=A+B+C; s -/+ 1 are primes.
 * @author Gregory Morse
 */
public class A155173 extends FilterSequence {

  /** Construct the sequence. */
  public A155173() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      n.square().add(n).add(1).isProbablePrime() && n.square().add(n).subtract(1).isProbablePrime());
  }
}
