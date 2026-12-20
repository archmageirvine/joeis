package irvine.oeis.a213;

import irvine.oeis.HyperoperationSequence;

/**
 * A213619 Let m be the n-th hyperoperation applied to n (see A189896). a(n) is the m-th hyperoperation applied to n and m.
 * @author Georg Fischer
 */
public class A213619 extends HyperoperationSequence {

  /** Construct the sequence. */
  public A213619() {
    super(0, n -> {
      final long m = hyper(n, n, n).longValueExact();
      return hyper(m, n, m);
    });
  }
}
