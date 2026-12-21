package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381871 Numbers whose prime indices cannot be partitioned into constant blocks having a common sum.
 * @author Gregory Morse
 */
public class A381871 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381871() {
    super(1, 1, new A381995(), k -> k.isZero());
  }
}
