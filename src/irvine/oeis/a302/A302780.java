package irvine.oeis.a302;

import irvine.oeis.a286.A286560;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A302780 Restricted growth sequence transform of 4-tuple [H(H(n-1)), H(n-H(n-1)), Q(n-Q(n-1)), Q(n-Q(n-2))] where H = A004001 and Q = A005185.
 * @author Gregory Morse
 */
public class A302780 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A302780() {
    super(1, new A286560());
  }
}
