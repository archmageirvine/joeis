package irvine.oeis.a130;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A130575 Fixed points of the permutations A130571, A130572, A130573 and A130574.
 * @author Gregory Morse
 */
public class A130575 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A130575() {
    super(0, new A130571());
  }
}
