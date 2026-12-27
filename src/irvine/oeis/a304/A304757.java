package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304757 Restricted growth sequence transform of A046523(A304755(n)).
 * @author Gregory Morse
 */
public class A304757 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304757() {
    super(1, new SimpleTransformSequence(1, new A304755(), new A046523()::a));
  }
}
