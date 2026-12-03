package irvine.oeis.a253;

import irvine.oeis.DirectSequence;
import irvine.oeis.a163.A163511;
import irvine.oeis.a245.A245611;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A253891 Permutation of natural numbers: a(n) = A245611(A163511(n)).
 * @author Gregory Morse
 */
public class A253891 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A253891() {
    super(0, DirectSequence.create(new A245611()), new A163511());
  }
}
