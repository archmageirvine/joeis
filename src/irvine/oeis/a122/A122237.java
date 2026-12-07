package irvine.oeis.a122;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057548;
import irvine.oeis.a082.A082358;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A122237 a(n) = A057548(A082358(n)).
 * @author Gregory Morse
 */
public class A122237 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A122237() {
    super(0, DirectSequence.create(new A057548()), new A082358());
  }
}
