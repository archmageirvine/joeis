package irvine.oeis.a387;

import irvine.oeis.FilterPositionSequence;

/**
 * A387176 Numbers whose prime indices do not have choosable sets of strict integer partitions. Zeros of A387115.
 * @author Gregory Morse
 */
public class A387176 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A387176() {
    super(1, 1, new A387115(), 0);
  }
}
