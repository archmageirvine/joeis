package irvine.oeis.a131;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003261;
import irvine.oeis.a031.A031286;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A131841 Additive persistence of Woodall numbers.
 * @author Gregory Morse
 */
public class A131841 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A131841() {
    super(1, DirectSequence.create(new A031286()), new A003261());
  }
}
