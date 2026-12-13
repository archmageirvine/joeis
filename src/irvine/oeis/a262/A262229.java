package irvine.oeis.a262;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a062.A062918;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A262229 Numbers m such that A000217(m) &gt; A062918(m).
 * @author Gregory Morse
 */
public class A262229 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A262229() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A000217().skip(1), new A062918()), POSITIVE);
  }
}
