package irvine.oeis.a380;

import irvine.oeis.gf.AbsoluteReciprocalSeries;

/**
 * A380708 G.f. A(x) satisfies A(x) = 1 + x*abs( 1/A(x) )^2.
 * @author Gregory Morse
 */
public class A380708 extends AbsoluteReciprocalSeries {
  /** Construct the sequence. */
  public A380708() {
    super(2, false);
  }
}
