package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304732 Restricted growth sequence transform of A046523(A304531(n)).
 * @author Gregory Morse
 */
public class A304732 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304732() {
    super(1, new SimpleTransformSequence(1, new A304531(), new A046523()::a));
  }
}
