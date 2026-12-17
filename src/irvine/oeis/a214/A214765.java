package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214765 G.f. satisfies: A(x) = 1/A(-x*A(x)^5).
 * @author Gregory Morse
 */
public class A214765 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214765() {
    super(5, false);
  }
}
