package irvine.oeis.a241;

import java.util.Collections;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a237.A237270;

/**
 * A241559 Largest part of the symmetric representation of sigma(n).
 * @author Gregory Morse
 */
public class A241559 extends LambdaSequence {

  /** Construct the sequence. */
  public A241559() {
    super(1, n -> Collections.max(A237270.symmetricRepresentationSigma(n)));
  }
}
