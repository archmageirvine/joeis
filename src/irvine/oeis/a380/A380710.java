package irvine.oeis.a380;

import irvine.oeis.gf.AbsoluteReciprocalSeries;

/**
 * A380710 G.f. A(x) satisfies A(x) = 1 + x*A(x)*abs( 1/A(x)^2 ).
 * @author Gregory Morse
 */
public class A380710 extends AbsoluteReciprocalSeries {
  /** Construct the sequence. */
  public A380710() {
    super(2, true);
  }
}
