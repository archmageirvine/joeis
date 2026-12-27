package irvine.oeis.a303;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303779 Restricted growth sequence transform of A278222(A303775(n)).
 * @author Gregory Morse
 */
public class A303779 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A303779() {
    super(0, new SimpleTransformSequence(0, new A303775(), new A278222()::a));
  }
}
