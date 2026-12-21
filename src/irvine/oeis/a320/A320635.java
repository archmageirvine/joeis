package irvine.oeis.a320;

import irvine.oeis.FilterSequence;
import irvine.oeis.HeinzComponents;

/**
 * A320635 MM-numbers of simple labeled connected graphs spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320635 extends FilterSequence {

  /** Construct the sequence. */
  public A320635() {
    super(1, new A320458(), HeinzComponents::connected);
  }
}
