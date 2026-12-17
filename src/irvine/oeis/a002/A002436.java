package irvine.oeis.a002;

import irvine.oeis.gf.EgfSequence;

/**
 * A002436 E.g.f.: Sum_{n &gt;= 0} a(n)*x^(2*n)/(2*n)! = sec(2*x).
 * @author Sean A. Irvine
 */
public class A002436 extends EgfSequence {

  /** Construct the sequence. */
  public A002436() {
    super(0, 2, "sec(2*x)");
  }
}
