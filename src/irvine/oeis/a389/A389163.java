package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389163 a(n) = A325973(A228058(n)), where A325973 is the arithmetic mean of {sum of unitary divisors} and {sum of squarefree divisors} and A228058 gives the numbers satisfying Euler's condition for odd perfect numbers.
 * @author Gregory Morse
 */
public class A389163 extends SimpleTransformSequence {

  private static final A048250 SQUAREFREE_SUM = new A048250();

  private static Z average(final Z n) {
    return Functions.USIGMA1.z(n).add(SQUAREFREE_SUM.a(n)).divide2();
  }

  /** Construct the sequence. */
  public A389163() {
    super(1, new A228058(), A389163::average);
  }
}
