package irvine.oeis.a137;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a116.A116127;

/**
 * A137242 Numbers n such that A116127(n) = 2.
 * @author Gregory Morse
 */
public class A137242 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A137242() {
    super(1, 1, new A116127(), 2);
  }
}
