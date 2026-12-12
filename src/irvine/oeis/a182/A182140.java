package irvine.oeis.a182;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a060.A060968;
import irvine.oeis.a201.A201629;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A182140 Numbers n such that A060968(n) = A201629(n).
 * @author Gregory Morse
 */
public class A182140 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A182140() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A060968(), new A201629().skip(1)), ZERO);
  }
}
