package irvine.oeis.a104;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a196.A196564;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A104638 Number of odd digits in n-th prime.
 * @author Gregory Morse
 */
public class A104638 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A104638() {
    super(1, DirectSequence.create(new A196564()), new A000040());
  }
}
