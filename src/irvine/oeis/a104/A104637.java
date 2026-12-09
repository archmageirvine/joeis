package irvine.oeis.a104;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a196.A196563;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A104637 Number of even digits in n-th prime.
 * @author Gregory Morse
 */
public class A104637 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A104637() {
    super(1, DirectSequence.create(new A196563()), new A000040());
  }
}
