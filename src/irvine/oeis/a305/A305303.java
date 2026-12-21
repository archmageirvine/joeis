package irvine.oeis.a305;

import irvine.oeis.a278.A278222;
import irvine.oeis.a291.A291760;
import irvine.oeis.a304.A304760;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305303 Restricted growth sequence transform of ordered pair [A278222(A304760(n)), A278222(A291760(n))], constructed from runlengths of 1-digits and 2-digits in base-3 representation of A254103(n).
 * @author Gregory Morse
 */
public class A305303 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305303() {
    super(0, new DirectTransformSequence(0, new A278222(), new A304760()),
      new DirectTransformSequence(0, new A278222(), new A291760()));
  }
}
