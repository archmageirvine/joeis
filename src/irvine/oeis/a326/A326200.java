package irvine.oeis.a326;

import irvine.oeis.a017.A017665;
import irvine.oeis.a017.A017666;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A326200 Lexicographically earliest sequence such that a(i) = a(j) =&gt; sigma(i)/i = sigma(j)/j for all i, j.
 * @author Gregory Morse
 */
public class A326200 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A326200() {
    super(1, new A017665(), new A017666());
  }
}
