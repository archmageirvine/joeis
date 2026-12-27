package irvine.oeis.a347;

import irvine.math.cr.CR;

/**
 * A347069 Rectangular array (T(n,k)), by downward antidiagonals: T(n,k) = position of k in the ordering of {h*e^m, h &gt;= 1, 0 &lt;= m &lt;= n}.
 * @author Gregory Morse
 */
public class A347069 extends A347068 {

  /** Construct the sequence. */
  public A347069() {
    super(CR.E.inverse());
  }
}
