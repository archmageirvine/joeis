package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.a303.A303751;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304729 Restricted growth sequence transform of A046523(A303751(n)).
 * @author Gregory Morse
 */
public class A304729 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304729() {
    super(1, new SimpleTransformSequence(1, new A303751(), new A046523()::a));
  }
}
