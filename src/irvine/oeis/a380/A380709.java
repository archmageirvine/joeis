package irvine.oeis.a380;

import irvine.oeis.gf.AbsoluteReciprocalSeries;

/**
 * A380709 G.f. A(x) satisfies A(x) = 1 + x*abs( 1/A(x) )^3.
 * @author Gregory Morse
 */
public class A380709 extends AbsoluteReciprocalSeries {
  /** Construct the sequence. */
  public A380709() {
    super(3, false);
  }
}
