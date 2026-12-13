package irvine.oeis.a241;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a237.A237270;

/**
 * A241838 Column 1 of A237270, also the right border.
 * @author Gregory Morse
 */
public class A241838 extends LambdaSequence {

  /** Construct the sequence. */
  public A241838() {
    super(1, n -> A237270.symmetricRepresentationSigma(n).get(0));
  }
}
