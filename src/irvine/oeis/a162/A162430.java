package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162430 Square table defined by T(n,k) = Sum_{m=k(k+1)/2..k(k+1)/2+k} [x^m] S(x)^n for n&gt;=1, k&gt;=0, where S(x) = Sum_{n&gt;=0} x^(n(n+1)/2), as read by antidiagonals.
 * @author Gregory Morse
 */
public class A162430 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162430() {
    super(1, false, Projection.TABLE, 0);
  }
}
