package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381991 Numbers whose prime indices have a unique multiset partition into constant multisets with distinct sums.
 * @author Gregory Morse
 */
public class A381991 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381991() {
    super(1, 1, new A381635(), k -> k.isOne());
  }
}
