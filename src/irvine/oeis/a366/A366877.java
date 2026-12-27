package irvine.oeis.a366;

import irvine.oeis.a337.A337377;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366877 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A337377(i) = A337377(j) for all i, j &gt;= 0, where A337377 is the primorial deflation (denominator) of Doudna sequence.
 * @author Gregory Morse
 */
public class A366877 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366877() {
    super(0, new A337377());
  }
}
