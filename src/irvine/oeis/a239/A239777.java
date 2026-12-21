package irvine.oeis.a239;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A239777 Number of pairs of functions f, g on a size n set into itself satisfying f(g(g(x))) = f(x).
 * @author Gregory Morse
 */
public class A239777 extends LambdaSequence {

  /** Construct the sequence. */
  public A239777() {
    super(0, n -> EndofunctionPowerPairs.invariant(Math.toIntExact(n), 2));
  }
}
