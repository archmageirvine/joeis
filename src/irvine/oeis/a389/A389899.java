package irvine.oeis.a389;

import irvine.oeis.DirectSequence;
import irvine.oeis.a126.A126760;
import irvine.oeis.a343.A343029;
import irvine.oeis.a343.A343030;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A389899 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A343029(A126760(i)) = A343029(A126760(j)) and A343030(A126760(i)) = A343030(A126760(j)) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A389899 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A389899() {
    super(0,
      new DirectTransformSequence(0, DirectSequence.create(new A343029()),
      new A126760()),
      new DirectTransformSequence(0, DirectSequence.create(new A343030()),
      new A126760()));
  }
}
