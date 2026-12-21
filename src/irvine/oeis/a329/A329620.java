package irvine.oeis.a329;

import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329620 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A046523(n), A246277(A324886(n))].
 * @author Gregory Morse
 */
public class A329620 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329620() {
    super(1, new A046523(), new A329345());
  }
}
