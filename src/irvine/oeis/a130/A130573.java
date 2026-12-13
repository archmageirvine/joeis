package irvine.oeis.a130;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A130573 A130571(A130571(n)).
 * @author Gregory Morse
 */
public class A130573 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A130573() {
    super(0, DirectSequence.create(new A130571()), new A130571());
  }
}
