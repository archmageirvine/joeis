package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381636 Numbers whose prime indices cannot be partitioned into constant blocks with distinct sums.
 * @author Gregory Morse
 */
public class A381636 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381636() {
    super(1, 1, new A381635(), k -> k.isZero());
  }
}
