package irvine.oeis.a245;

import irvine.oeis.a010.A010060;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A245939 Index sequence for limit-reversing A010060; see Comments.
 * @author Gregory Morse
 */
public class A245939 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A245939() {
    super(0, new A010060(), 0, 1, true, true);
  }
}
