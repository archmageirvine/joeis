package irvine.oeis.a387;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;

/**
 * A387177 Numbers whose prime indices have choosable sets of strict integer partitions. Positions of nonzero terms in A387115.
 * @author Gregory Morse
 */
public class A387177 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A387177() {
    super(1, 1, new A387115(), FilterSequence.NONZERO);
  }
}
