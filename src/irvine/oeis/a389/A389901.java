package irvine.oeis.a389;

import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007814;
import irvine.oeis.a007.A007949;
import irvine.oeis.a126.A126760;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A389901 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A007814(A126760(i)) = A007814(A126760(j)) and A007949(A126760(i)) = A007949(A126760(j)) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A389901 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A389901() {
    super(1,
      new DirectTransformSequence(1, DirectSequence.create(new A007814()),
      new A126760()),
      new DirectTransformSequence(1, DirectSequence.create(new A007949()),
      new A126760()));
  }
}
