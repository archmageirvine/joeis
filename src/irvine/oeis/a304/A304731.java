package irvine.oeis.a304;

import irvine.oeis.a246.A246277;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304731 Restricted growth sequence transform of A246277(A304531(n)).
 * @author Gregory Morse
 */
public class A304731 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304731() {
    super(1, new SimpleTransformSequence(1, new A304531(), new A246277()::a));
  }
}
