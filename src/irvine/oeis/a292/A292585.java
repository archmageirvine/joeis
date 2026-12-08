package irvine.oeis.a292;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292585 Restricted growth sequence transform of A278222(A292385(n)).
 * @author Gregory Morse
 */
public class A292585 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A292585() {
    super(1, new SimpleTransformSequence(new A292385(), new A278222()::a));
  }
}
