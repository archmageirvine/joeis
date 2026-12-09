package irvine.oeis.a097;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A097622 A097621(A097621(n)).
 * @author Gregory Morse
 */
public class A097622 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A097622() {
    super(1, DirectSequence.forceCreate(1, new A097621()), new A097621());
  }
}
