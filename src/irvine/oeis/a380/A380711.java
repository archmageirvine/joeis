package irvine.oeis.a380;

import irvine.oeis.gf.AbsoluteReciprocalSeries;

/**
 * A380711 G.f. A(x) satisfies A(x) = 1 + x*A(x)*abs( 1/A(x)^3 ).
 * @author Gregory Morse
 */
public class A380711 extends AbsoluteReciprocalSeries {
  /** Construct the sequence. */
  public A380711() {
    super(3, true);
  }
}
