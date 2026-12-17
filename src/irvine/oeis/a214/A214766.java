package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214766 G.f. satisfies: A(x) = 1/A(-x*A(x)^6).
 * @author Gregory Morse
 */
public class A214766 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214766() {
    super(6, false);
  }
}
