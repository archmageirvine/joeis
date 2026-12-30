package irvine.oeis.a245;

import irvine.oeis.ComplementSequence;
import irvine.oeis.PairSumSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a002.A002620;

/**
 * A245585 Numbers that cannot be written as sum of two quarter-squares, cf. A002620.
 * @author Gregory Morse
 */
public class A245585 extends ComplementSequence {

  /** Construct the sequence. */
  public A245585() {
    super(1, new UnionSequence(new A002620().skip(1), new PairSumSequence(new A002620().skip(2))));
  }
}
