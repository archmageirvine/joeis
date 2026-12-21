package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381870 Numbers whose prime indices have a unique multiset partition into sets with distinct sums.
 * @author Gregory Morse
 */
public class A381870 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381870() {
    super(1, 1, new A381633(), k -> k.isOne());
  }
}
