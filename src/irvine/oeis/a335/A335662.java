package irvine.oeis.a335;

import irvine.oeis.FilterPositionSequence;

/**
 * A335662 Numbers k such that A335660(k) = 2.
 * @author Gregory Morse
 */
public class A335662 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A335662() {
    super(1, 1, new A335660(), 2);
  }
}
