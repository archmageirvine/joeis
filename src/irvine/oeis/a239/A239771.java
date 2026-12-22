package irvine.oeis.a239;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A239771 Number of pairs of functions (f,g) from a size n set into itself satisfying f(x) = g(g(f(x))).
 * @author Gregory Morse
 */
public class A239771 extends LambdaSequence {

  /** Construct the sequence. */
  public A239771() {
    super(0, n -> EndofunctionPowerPairs.fixedImage(Math.toIntExact(n), 2));
  }
}
