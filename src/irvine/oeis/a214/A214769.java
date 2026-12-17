package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214769 G.f. satisfies: A(x) = 1/A(-x*A(x)^9).
 * @author Gregory Morse
 */
public class A214769 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214769() {
    super(9, false);
  }
}
