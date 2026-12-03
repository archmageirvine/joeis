package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003188;
import irvine.oeis.a278.A278233;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286383 a(n) = A278233(A003188(n)).
 * @author Gregory Morse
 */
public class A286383 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286383() {
    super(1, DirectSequence.create(new A278233()), new A003188());
  }
}
