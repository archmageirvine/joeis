package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389208 Numbers satisfying Euler's condition for odd perfect numbers, with the squarefree part subtracted: a(n) = A326128(A228058(n)), where A326128(n) = n - A007913(n).
 * @author Gregory Morse
 */
public class A389208 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389208() {
    super(1, new A228058(), n -> n.subtract(Functions.CORE.z(n)));
  }
}
