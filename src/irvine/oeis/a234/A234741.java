package irvine.oeis.a234;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234741 a(n) is the base-2 carryless product of the prime factors of n; Encoding of the product of the polynomials over GF(2) represented by the prime factors of n (with multiplicity).
 * polynomials over GF(2) represented by the prime factors of n (with multiplicity).
 * @author Gregory Morse
 */
public class A234741 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234741() {
    super(1, new A000027(), BinaryPolynomialTransforms::carrylessProduct);
  }
}
