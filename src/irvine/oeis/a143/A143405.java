package irvine.oeis.a143;

import irvine.oeis.gf.EgfSequence;

/**
 * A143405 Number of forests of labeled rooted trees of height at most 1, with n labels, where any root may contain &gt;= 1 labels, also row sums of A143395, A143396 and A143397.
 *
 * E.g.f.: exp(exp(x)*(exp(x)-1))
 * @author Georg Fischer
 */
public class A143405 extends EgfSequence {

  /** Construct the sequence. */
  public A143405() {
    super(0, "exp((exp(x)*(exp(x)-1)))");
  }
}
