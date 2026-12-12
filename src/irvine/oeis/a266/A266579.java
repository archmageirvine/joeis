package irvine.oeis.a266;

import irvine.oeis.a000.A000217;
import irvine.oeis.a001.A001040;
import irvine.oeis.a001.A001053;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A266579 Numerator of the continued fraction [Sum_{k=0..n} k; 1, 2, 3,..., n].
 * @author Gregory Morse
 */
public class A266579 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A266579() {
    super(1, (n, s) -> s[1].a(n + 1).multiply(s[0].a(n)).add(s[2].a(n + 1)),
      source(0, new A000217()), source(0, new A001040()), source(0, new A001053()));
  }
}
