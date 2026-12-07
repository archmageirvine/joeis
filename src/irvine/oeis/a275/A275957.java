package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a060.A060125;
import irvine.oeis.a225.A225901;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275957 Permutation of nonnegative integers: a(n) = A225901(A060125(n)).
 * @author Gregory Morse
 */
public class A275957 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275957() {
    super(0, DirectSequence.create(new A225901()), new A060125());
  }
}
