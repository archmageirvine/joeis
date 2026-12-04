package irvine.oeis.a280;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280493 Sum of GF(2)[X] divisors of n: the sum is ordinary sum of integers, the summands being all the natural numbers whose binary expansions encode such (0,1)-polynomials that divide the (0,1)-polynomial encoded by n when the polynomial factorization is done over the field GF(2).
 * numbers whose binary expansions encode such (0,1)-polynomials that divide the (0,1)-polynomial encoded by n when
 * the polynomial factorization is done over the field GF(2).
 * @author Gregory Morse
 */
public class A280493 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280493() {
    super(1, new A000027(), BinaryPolynomialTransforms::divisorSum);
  }
}
