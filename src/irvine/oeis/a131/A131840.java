package irvine.oeis.a131;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002064;
import irvine.oeis.a031.A031286;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A131840 Additive persistence of Cullen numbers.
 * @author Gregory Morse
 */
public class A131840 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A131840() {
    super(1, DirectSequence.create(new A031286()), new A002064());
  }
}
