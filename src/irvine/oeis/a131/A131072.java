package irvine.oeis.a131;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a081.A081211;
import irvine.oeis.a081.A081213;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A131072 Numbers m such that A081211(m) &lt;&gt; A081213(m).
 * @author Gregory Morse
 */
public class A131072 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A131072() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A081211(), new A081213()), NONZERO);
  }
}
