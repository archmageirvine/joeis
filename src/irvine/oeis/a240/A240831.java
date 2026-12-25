package irvine.oeis.a240;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.CallaghanSequence;

/**
 * A240831 Sequence U(n) arising from analysis of structure of A240830.
 * @author Gregory Morse
 */
public class A240831 extends LambdaSequence {

  /** Construct the sequence. */
  public A240831() {
    super(2, new CallaghanSequence(7)::lagValue);
  }
}
