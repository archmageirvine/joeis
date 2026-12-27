package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.a282.A282291;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304098 Restricted growth sequence transform of A046523(A282291(n)).
 * @author Gregory Morse
 */
public class A304098 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304098() {
    super(1, new SimpleTransformSequence(1, new A282291(), new A046523()::a));
  }
}
