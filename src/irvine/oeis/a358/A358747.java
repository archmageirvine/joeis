package irvine.oeis.a358;

import irvine.oeis.PrependSequence;
import irvine.oeis.a007.A007814;
import irvine.oeis.a007.A007949;
import irvine.oeis.a324.A324198;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A358747 Lexicographically earliest infinite sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A007814(n), A007949(n), A324198(n)] when n &gt; 1, with f(1) = 1.
 * @author Gregory Morse
 */
public class A358747 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A358747() {
    super(1,
      new PrependSequence(new A007814().skip(1), -1),
      new PrependSequence(new A007949().skip(1), -1),
      new PrependSequence(new A324198().skip(2), -1));
  }
}
