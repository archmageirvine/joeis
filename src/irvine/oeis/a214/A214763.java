package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214763 G.f. satisfies: A(x) = 1/A(-x*A(x)^3).
 * @author Gregory Morse
 */
public class A214763 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214763() {
    super(3, false);
  }
}
