package irvine.oeis.a272;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a072.A072499;
import irvine.oeis.a072.A072504;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A272533 Numbers n such that A072499(n)!=A072504(n).
 * @author Gregory Morse
 */
public class A272533 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A272533() {
    super(1, 1, new TupleTransformSequence(1, TupleTransformSequence.DEC, "",
        new A072499(), new A072504()), NONZERO);
  }
}
