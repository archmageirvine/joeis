package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a060.A060125;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275958 Permutation of nonnegative integers: a(n) = A060125(A225901(n)).
 * @author Gregory Morse
 */
public class A275958 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275958() {
    super(0, DirectSequence.create(new A060125()), new A225901());
  }
}
