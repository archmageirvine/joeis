package irvine.oeis.a358;

import irvine.oeis.DirectSequence;
import irvine.oeis.a038.A038580;
import irvine.oeis.a262.A262275;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A358179 Prime numbers with prime indices in A333244.
 * @author Gregory Morse
 */
public class A358179 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A358179() {
    super(1, DirectSequence.create(new A038580()), new A262275());
  }
}
