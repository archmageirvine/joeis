package irvine.oeis.a395;

import irvine.math.group.ReducedTotientDivisorMinimum;
import irvine.oeis.LambdaSequence;

/**
 * A395584
 * @author Gregory Morse
 */
public class A395584 extends LambdaSequence {

  /** Construct the sequence. */
  public A395584() {
    super(1, n -> ReducedTotientDivisorMinimum.smallest(Math.toIntExact(n), true));
  }
}
