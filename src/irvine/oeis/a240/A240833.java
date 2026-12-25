package irvine.oeis.a240;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.CallaghanSequence;

/**
 * A240833 Sequence U(n) arising from analysis of structure of A046702.
 * @author Gregory Morse
 */
public class A240833 extends LambdaSequence {

  /** Construct the sequence. */
  public A240833() {
    super(2, new CallaghanSequence(3)::lagValue);
  }
}
