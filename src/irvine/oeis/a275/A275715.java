package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a243.A243071;
import irvine.oeis.a249.A249823;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275715 Permutation of natural numbers: a(n) = A243071(A249823(n)).
 * @author Gregory Morse
 */
public class A275715 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275715() {
    super(1, DirectSequence.create(new A243071()), new A249823());
  }
}
