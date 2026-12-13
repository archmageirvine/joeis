package irvine.oeis.a102;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a083.A083500;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A102306 Numbers k such that A083500(k) differs from A102305(k).
 * @author Gregory Morse
 */
public class A102306 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A102306() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A083500(), new A102305()), NONZERO);
  }
}
