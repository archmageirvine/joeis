package irvine.oeis.a319;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a054.A054861;
import irvine.oeis.a090.A090616;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A319317 Numbers k such that A090616(k) &gt; A054861(k).
 * @author Gregory Morse
 */
public class A319317 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A319317() {
    super(1, 0, new TupleTransformSequence(0, TupleTransformSequence.DEC, "",
        new A090616(), new A054861()), POSITIVE);
  }
}
