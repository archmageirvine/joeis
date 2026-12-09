package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275734 Prime-factorization representations of "factorial base slope polynomials": a(0) = 1; for n &gt;= 1, a(n) = A275732(n) * a(A257684(n)).
 * @author Gregory Morse
 */
public class A275734 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275734() {
    super(0, DirectSequence.create(new A275735()), new A225901());
  }
}
