package irvine.oeis.a378;

import irvine.oeis.a046.A046523;
import irvine.oeis.a119.A119347;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A378602 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(i) = A046523(j) and A119347(i) = A119347(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A378602 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A378602() {
    super(1, new A046523(), new A119347());
  }
}
