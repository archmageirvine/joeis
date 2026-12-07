package irvine.oeis.a136;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a196.A196564;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A136610 Number of odd digits in Fibonacci numbers.
 * @author Gregory Morse
 */
public class A136610 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A136610() {
    super(0, DirectSequence.create(new A196564()), new A000045());
  }
}
