package irvine.oeis.a243;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a220.A220644;

/**
 * A243316 Number of ways to reciprocally link elements of an n X 10 array either to themselves or to exactly one king-move neighbor.
 * @author Gregory Morse
 */
public class A243316 extends LambdaSequence {

  /** Construct the sequence. */
  public A243316() {
    super(0, new A220644().strip(10, false));
  }
}
