package irvine.oeis.a329;

import irvine.oeis.a219.A219175;
import irvine.oeis.a322.A322592;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329896 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A219175(i) = A219175(j) and A322592(i) = A322592(j) for all i, j.
 * @author Gregory Morse
 */
public class A329896 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329896() {
    super(1, new A219175(), new A322592());
  }
}
