package irvine.oeis.a286;

import irvine.oeis.a278.A278217;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286617 Restricted growth sequence of A278217 (prime-signature of A075159(1+n)).
 * @author Gregory Morse
 */
public class A286617 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286617() {
    super(0, new A278217());
  }
}
