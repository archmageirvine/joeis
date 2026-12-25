package irvine.oeis.a356;

import irvine.oeis.Combiner;
import irvine.oeis.a001.A001221;

/**
 * A356733 Number of neighborless parts in the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A356733 extends Combiner {

  /** Construct the sequence. */
  public A356733() {
    super(1, new A001221(), new A356735(), SUBTRACT);
  }
}
