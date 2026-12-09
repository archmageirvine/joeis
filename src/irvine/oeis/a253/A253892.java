package irvine.oeis.a253;

import irvine.oeis.DirectSequence;
import irvine.oeis.a243.A243071;
import irvine.oeis.a245.A245612;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A253892 Permutation of natural numbers: a(n) = A243071(A245612(n)).
 * @author Gregory Morse
 */
public class A253892 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A253892() {
    super(0, DirectSequence.create(new A243071()), new A245612());
  }
}
