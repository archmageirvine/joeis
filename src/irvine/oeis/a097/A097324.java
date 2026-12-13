package irvine.oeis.a097;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a049.A049606;
import irvine.oeis.a067.A067655;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A097324 Numbers n such that A067655(n) is different from A049606(n).
 * @author Gregory Morse
 */
public class A097324 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A097324() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A067655(), new A049606().skip(1)), NONZERO);
  }
}
