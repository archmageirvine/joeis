package irvine.oeis.a325;

import irvine.oeis.a046.A046523;
import irvine.oeis.a324.A324213;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A325980 Lexicographically earliest sequence such that a(i) = a(j) =&gt; A046523(i) = A046523(j) and A324213(i) = A324213(j) for all i, j.
 * @author Gregory Morse
 */
public class A325980 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A325980() {
    super(1, new A046523(), new A324213());
  }
}
