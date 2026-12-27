package irvine.oeis.a304;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304088 Restricted growth sequence transform of A278222(A304083(n)).
 * @author Gregory Morse
 */
public class A304088 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304088() {
    super(0, new SimpleTransformSequence(0, new A304083(), new A278222()::a));
  }
}
