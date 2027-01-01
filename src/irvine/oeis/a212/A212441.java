package irvine.oeis.a212;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181935;

/**
 * A212441 Numbers whose binary representations have odd curling numbers, cf. A181935.
 * @author Gregory Morse
 */
public class A212441 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A212441() {
    super(1, 0, new A181935(), n -> n.isOdd());
  }
}
