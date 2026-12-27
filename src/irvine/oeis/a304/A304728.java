package irvine.oeis.a304;

import irvine.oeis.a246.A246277;
import irvine.oeis.a303.A303751;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304728 Restricted growth sequence transform of A246277(A303751(n)).
 * @author Gregory Morse
 */
public class A304728 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304728() {
    super(1, new SimpleTransformSequence(1, new A303751(), new A246277()::a));
  }
}
