package irvine.oeis.a335;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000002;

/**
 * A335075 Positions of 1's when Kolakoski sequence is grouped into four independent numbers as 1, 2, 11, 22.
 * @author Gregory Morse
 */
public class A335075 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A335075() {
    super(1, 1, new A000002(), (n, t) -> (n & 1) != 0 && t.isOne());
  }
}
