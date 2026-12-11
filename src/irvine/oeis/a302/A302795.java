package irvine.oeis.a302;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A302795 Restricted growth sequence transform of A278222(A302793(n)).
 * @author Gregory Morse
 */
public class A302795 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A302795() {
    super(0, new DirectTransformSequence(0, new A278222(), new A302793()));
  }
}
