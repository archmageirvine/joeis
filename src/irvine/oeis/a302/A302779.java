package irvine.oeis.a302;

import irvine.oeis.a286.A286559;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A302779 Restricted growth sequence transform of ordered pair [Q(n-Q(n-1)), Q(n-Q(n-2))], the left &amp; right summand of Hofstadter Q-sequence A005185.
 * @author Gregory Morse
 */
public class A302779 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A302779() {
    super(1, new A286559());
  }
}
