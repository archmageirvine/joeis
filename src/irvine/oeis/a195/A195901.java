package irvine.oeis.a195;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a141.A141822;

/**
 * A195901 Integers k&gt;1 such that A141822(k)=5.
 * @author Georg Fischer
 */
public class A195901 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A195901() {
    super(1, 2, new A141822(), 5);
  }
}
