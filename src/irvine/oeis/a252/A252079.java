package irvine.oeis.a252;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A252079 Fixed points of permutations A252022 and A252023.
 * @author Gregory Morse
 */
public class A252079 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A252079() {
    super(1, new A252022());
  }
}
