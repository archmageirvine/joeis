package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.a281.A281978;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304730 Restricted growth sequence transform of A046523(A281978(n)).
 * @author Gregory Morse
 */
public class A304730 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304730() {
    super(1, new SimpleTransformSequence(1, new A281978(), new A046523()::a));
  }
}
