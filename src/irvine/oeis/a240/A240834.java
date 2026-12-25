package irvine.oeis.a240;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.CallaghanSequence;

/**
 * A240834 Sequence R(n) arising from analysis of structure of A046702.
 * @author Gregory Morse
 */
public class A240834 extends LambdaSequence {

  /** Construct the sequence. */
  public A240834() {
    super(1, new CallaghanSequence(3)::lagIndex);
  }
}
