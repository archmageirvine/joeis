package irvine.oeis.a304;

import irvine.oeis.a278.A278222;
import irvine.oeis.a302.A302853;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304097 Restricted growth sequence transform of A278222(A302853(n)).
 * @author Gregory Morse
 */
public class A304097 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304097() {
    super(0, new SimpleTransformSequence(0, new A302853(), new A278222()::a));
  }
}
