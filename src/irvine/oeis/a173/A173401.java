package irvine.oeis.a173;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a054.A054546;
import irvine.oeis.a075.A075526;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A173401 Numbers k such that A075526(k-1) = A054546(k).
 * @author Gregory Morse
 */
public class A173401 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A173401() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A075526(), new A054546()), ZERO);
  }
}
