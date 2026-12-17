package irvine.oeis.a086;

import irvine.oeis.gf.EgfSequence;

/**
 * A086660 Stirling transform of Hermite numbers: Sum_{k=0..n} Stirling2(n,k) * HermiteH(k,0).
 *
 * E.g.f.: exp(-(exp(x)-1)^2)
 * @author Georg Fischer
 */
public class A086660 extends EgfSequence {

  /** Construct the sequence. */
  public A086660() {
    super(0, "exp((-((exp(x)-1)^2)))");
  }
}
