package irvine.oeis.a335;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A335878 Numbers k such that A329697(k) = A331410(k).
 * @author Gregory Morse
 */
public class A335878 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A335878() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A329697(), new A331410()), ZERO);
  }
}
