package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389166 a(n) is the largest square dividing the numbers satisfying Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A389166 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389166() {
    super(1, new A228058(), n -> n.divide(Functions.CORE.z(n)));
  }
}
