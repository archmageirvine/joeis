package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a277.A277699;
import irvine.oeis.a278.A278222;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286376 a(n) = A278222(A277699(n)).
 * @author Gregory Morse
 */
public class A286376 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286376() {
    super(1, DirectSequence.create(new A278222()), new A277699());
  }
}
