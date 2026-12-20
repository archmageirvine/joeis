package irvine.oeis.a241;

import java.util.Collections;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a237.A237270;

/**
 * A241558 Smallest part of the symmetric representation of sigma(n).
 * @author Gregory Morse
 */
public class A241558 extends LambdaSequence {

  /** Construct the sequence. */
  public A241558() {
    super(1, n -> Collections.min(A237270.symmetricRepresentationSigma(n)));
  }
}
