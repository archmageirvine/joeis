package irvine.oeis.a359;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a246.A246600;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A359080 Numbers k such that A246600(k) = A000005(k).
 * @author Gregory Morse
 */
public class A359080 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359080() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A246600(), new A000005()), ZERO);
  }
}
