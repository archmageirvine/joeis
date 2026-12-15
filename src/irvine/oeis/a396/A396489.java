package irvine.oeis.a396;

import irvine.math.group.ReducedTotientDivisorMinimum;
import irvine.oeis.LambdaSequence;

/**
 * A396489
 * @author Gregory Morse
 */
public class A396489 extends LambdaSequence {

  /** Construct the sequence. */
  public A396489() {
    super(1, n -> ReducedTotientDivisorMinimum.smallest(Math.toIntExact(n), false));
  }
}
