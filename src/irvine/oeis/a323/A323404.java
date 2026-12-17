package irvine.oeis.a323;

import irvine.oeis.a003.A003557;
import irvine.oeis.a023.A023900;
import irvine.oeis.a063.A063994;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323404 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = [A003557(n), A023900(n), A063994(n)].
 * @author Gregory Morse
 */
public class A323404 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323404() {
    super(1, new A003557(), new A023900(), new A063994());
  }
}
