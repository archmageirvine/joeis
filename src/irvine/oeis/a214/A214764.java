package irvine.oeis.a214;

import irvine.oeis.gf.ReciprocalMeanSequence;

/**
 * A214764 G.f. satisfies: A(x) = 1/A(-x*A(x)^4).
 * @author Gregory Morse
 */
public class A214764 extends ReciprocalMeanSequence {

  /** Construct the sequence. */
  public A214764() {
    super(4, false);
  }
}
