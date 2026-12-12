package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a048.A048250;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325320
 * @author Gregory Morse
 */
public class A325320 extends SimpleTransformSequence {

  private static final A048250 SQUAREFREE_SUM = new A048250();

  private static Z properNonsquarefree(final Z n) {
    return Functions.ALIQUOT.z(n).subtract(SQUAREFREE_SUM.a(n));
  }

  /** Construct the sequence. */
  public A325320() {
    super(1, new A228058(), A325320::properNonsquarefree);
  }
}
