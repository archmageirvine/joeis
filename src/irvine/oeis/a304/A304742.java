package irvine.oeis.a304;

import irvine.oeis.a246.A246277;
import irvine.oeis.a280.A280866;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A304742 Restricted growth sequence transform of A246277(A280866(n)).
 * @author Gregory Morse
 */
public class A304742 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304742() {
    super(1, new DirectTransformSequence(1, new A246277(), new A280866()));
  }
}
