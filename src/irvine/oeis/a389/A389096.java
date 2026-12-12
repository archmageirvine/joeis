package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389096
 * @author Gregory Morse
 */
public class A389096 extends SimpleTransformSequence {

  private static final A048250 SQUAREFREE_SUM = new A048250();

  private static Z sum(final Z n) {
    return Functions.SIGMA1.z(n).subtract(SQUAREFREE_SUM.a(n));
  }

  /** Construct the sequence. */
  public A389096() {
    super(1, new A228058(), A389096::sum);
  }
}
