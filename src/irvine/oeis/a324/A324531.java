package irvine.oeis.a324;

import irvine.oeis.PrependSequence;
import irvine.oeis.a278.A278222;
import irvine.oeis.a318.A318458;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324531 Lexicographically earliest sequence such that for all i, j &gt;= 1, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A278222(n), A318458(n)] for all other numbers, except f(1) = 0.
 * @author Gregory Morse
 */
public class A324531 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324531() {
    super(1, new PrependSequence(new A278222().skip(2), -1), new PrependSequence(new A318458().skip(1), -1));
  }
}
