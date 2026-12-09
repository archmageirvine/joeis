package irvine.oeis.a360;

import irvine.oeis.DirectSequence;
import irvine.oeis.a028.A028898;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A360506 Read A360505(n) as if it were a base-3 string and write it in base 10.
 * @author Gregory Morse
 */
public class A360506 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A360506() {
    super(1, DirectSequence.create(new A028898()), new A360505());
  }
}
