package irvine.oeis.a305;

import irvine.oeis.a278.A278222;
import irvine.oeis.a291.A291763;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305433 Restricted growth sequence transform of ordered pair [A278222(A305295(n)), A278222(A291763(n))], constructed from runlengths of 1-digits and 2-digits in base-3 representation of A245612(n).
 * @author Gregory Morse
 */
public class A305433 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305433() {
    super(0, new DirectTransformSequence(0, new A278222(), new A305295()),
      new DirectTransformSequence(0, new A278222(), new A291763()));
  }
}
