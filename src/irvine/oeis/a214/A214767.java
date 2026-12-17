package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214767 G.f. satisfies: A(x) = 1/A(-x*A(x)^7).
 * @author Gregory Morse
 */
public class A214767 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214767() {
    super(7, false);
  }
}
