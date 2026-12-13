package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389203 Sum of divisors of the numbers satisfying Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A389203 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389203() {
    super(1, new A228058(), Functions.SIGMA1::z);
  }
}
