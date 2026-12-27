package irvine.oeis.a366;

import irvine.oeis.a337.A337376;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366876 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A337376(i) = A337376(j) for all i, j &gt;= 0, where A337376 is the primorial deflation (numerator) of Doudna sequence.
 * @author Gregory Morse
 */
public class A366876 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366876() {
    super(0, new A337376());
  }
}
