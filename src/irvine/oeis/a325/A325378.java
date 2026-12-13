package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325378 a(n) = A162296(A228058(n)) - A048250(A228058(n)), where A162296 is the sum of divisors that have a square factor, A048250 the sum of the squarefree divisors, and A228058 lists numbers satisfying Euler's condition for odd perfect numbers.
 * @author Gregory Morse
 */
public class A325378 extends SimpleTransformSequence {

  private static final A048250 SQUAREFREE_SUM = new A048250();

  private static Z difference(final Z n) {
    return Functions.SIGMA1.z(n).subtract(SQUAREFREE_SUM.a(n).multiply2());
  }

  /** Construct the sequence. */
  public A325378() {
    super(1, new A228058(), A325378::difference);
  }
}
