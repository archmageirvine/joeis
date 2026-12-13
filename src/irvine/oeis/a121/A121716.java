package irvine.oeis.a121;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;

/**
 * A121716 Fixed points of the permutations A121711, A121713, A121714 and A121715.
 * @author Gregory Morse
 */
public class A121716 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A121716() {
    super(1, 1, new A121711(), FilterSequence.FIXED_POINT);
  }
}
