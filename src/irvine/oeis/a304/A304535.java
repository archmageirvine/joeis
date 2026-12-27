package irvine.oeis.a304;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304535 Restricted growth sequence transform of A278222(A304533(n)).
 * @author Gregory Morse
 */
public class A304535 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304535() {
    super(0, new SimpleTransformSequence(0, new A304533(), new A278222()::a));
  }
}
