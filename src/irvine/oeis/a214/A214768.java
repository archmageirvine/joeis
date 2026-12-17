package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214768 G.f. satisfies: A(x) = 1/A(-x*A(x)^8).
 * @author Gregory Morse
 */
public class A214768 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214768() {
    super(8, false);
  }
}
