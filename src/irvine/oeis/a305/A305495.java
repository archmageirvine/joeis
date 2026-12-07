package irvine.oeis.a305;

import irvine.oeis.FilterPositionSequence;

/**
 * A305495 Positions of 0 in the fixed point of the morphism 0-&gt;120, 1-&gt;110, 2-&gt;100 applied to 1 (as in A305490).
 * A305490).
 * @author Gregory Morse
 */
public class A305495 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A305495() {
    super(1, new A305490(), 0);
  }
}
