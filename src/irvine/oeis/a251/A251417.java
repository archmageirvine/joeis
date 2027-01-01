package irvine.oeis.a251;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A251417 Lengths of runs of identical terms in A251416.
 * @author Gregory Morse
 */
public class A251417 extends RunLengthTransform {

  /** Construct the sequence. */
  public A251417() {
    super(1, new A251416());
  }
}
