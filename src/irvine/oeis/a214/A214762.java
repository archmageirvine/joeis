package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214762 G.f. satisfies: A(x) = 1/A(-x*A(x)^2).
 * @author Gregory Morse
 */
public class A214762 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214762() {
    super(2, false);
  }
}
