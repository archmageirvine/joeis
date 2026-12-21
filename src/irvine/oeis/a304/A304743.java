package irvine.oeis.a304;

import irvine.oeis.a046.A046523;
import irvine.oeis.a280.A280866;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A304743 Restricted growth sequence transform of A046523(A280866(n)).
 * @author Gregory Morse
 */
public class A304743 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304743() {
    super(1, new DirectTransformSequence(1, new A046523(), new A280866()));
  }
}
