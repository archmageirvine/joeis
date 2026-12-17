package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214761 G.f. satisfies: A(x) = 1/A(-x*A(x)).
 * @author Gregory Morse
 */
public class A214761 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214761() {
    super(1, false);
  }
}
