package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006068;
import irvine.oeis.a278.A278233;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286384 a(n) = A278233(A006068(n)).
 * @author Gregory Morse
 */
public class A286384 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286384() {
    super(1, DirectSequence.create(new A278233()), new A006068());
  }
}
