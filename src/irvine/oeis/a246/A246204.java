package irvine.oeis.a246;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A246204 Permutation of natural numbers: a(n) = A193231(A246202(n)).
 * @author Gregory Morse
 */
public class A246204 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A246204() {
    super(1, new A246202(), BinaryPolynomial::substituteXPlusOne);
  }
}
