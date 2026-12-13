package irvine.oeis.a130;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A130574 A130572(A130572(n)).
 * @author Gregory Morse
 */
public class A130574 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A130574() {
    super(0, DirectSequence.create(new A130572()), new A130572());
  }
}
