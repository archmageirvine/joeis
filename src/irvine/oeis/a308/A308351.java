package irvine.oeis.a308;

import irvine.oeis.gf.EgfSequence;

/**
 * A308351 For n &gt;= 2, a(n) = n*u(n-1) + n*(n-1)*u(n-2), where u = A292932; a(1)=1.
 *
 * E.g.f.: x*(1 + x)/(3 - 2*exp(x) + x)
 * @author Georg Fischer
 */
public class A308351 extends EgfSequence {

  /** Construct the sequence. */
  public A308351() {
    super(1, "(x*(1+x))/((3-(2*exp(x)))+x)");
  }
}
