package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A381213 Numbers k such that A381201(k) != A381203(k).
 * @author Gregory Morse
 */
public class A381213 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381213() {
    super(1, 2, new TupleTransformSequence(2, TupleTransformSequence.DEC, "",
        new A381201().skip(1), new A381203()), NONZERO);
  }
}
