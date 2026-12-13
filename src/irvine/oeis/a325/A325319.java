package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325319 a(n) = -A325313(A228058(n)).
 * @author Gregory Morse
 */
public class A325319 extends SimpleTransformSequence {

  private static final A048250 SQUAREFREE_SUM = new A048250();

  private static Z deficit(final Z n) {
    return n.subtract(SQUAREFREE_SUM.a(n));
  }

  /** Construct the sequence. */
  public A325319() {
    super(1, new A228058(), A325319::deficit);
  }
}
