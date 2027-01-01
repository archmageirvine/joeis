package irvine.oeis.a212;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a181.A181935;

/**
 * A212440 Numbers with even curling numbers of their binary representations, cf. A181935.
 * @author Gregory Morse
 */
public class A212440 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A212440() {
    super(1, 0, new A181935(), n -> n.isEven());
  }
}
