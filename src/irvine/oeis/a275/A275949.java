package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056170;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275949 Number of distinct nonzero digits that occur multiple times in factorial base representation of n: a(n) = A056170(A275735(n)).
 * @author Gregory Morse
 */
public class A275949 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275949() {
    super(0, DirectSequence.create(new A056170()), new A275735());
  }
}
