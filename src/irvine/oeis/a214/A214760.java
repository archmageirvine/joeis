package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214760 G.f. satisfies: A(x) = 1/A(-x*A(x)^3).
 * @author Gregory Morse
 */
public class A214760 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214760() {
    super(3, true);
  }
}
