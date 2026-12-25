package irvine.oeis.a240;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.CallaghanSequence;

/**
 * A240832 Sequence R(n) arising from analysis of structure of A240830.
 * @author Gregory Morse
 */
public class A240832 extends LambdaSequence {

  /** Construct the sequence. */
  public A240832() {
    super(1, new CallaghanSequence(7)::lagIndex);
  }
}
