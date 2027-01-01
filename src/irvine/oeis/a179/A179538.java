package irvine.oeis.a179;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a003.A003558;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179538 Numbers 2k+1 for which A003558(k), k&gt;=1, are record values of A003558.
 * @author Gregory Morse
 */
public class A179538 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179538() {
    super(1, new RecordPositionSequence(1, 1, new A003558().skip()), n -> n.multiply2().add(1));
  }
}
