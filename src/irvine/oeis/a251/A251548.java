package irvine.oeis.a251;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A251548 Lengths of runs of identical terms in A251546.
 * @author Gregory Morse
 */
public class A251548 extends RunLengthTransform {

  /** Construct the sequence. */
  public A251548() {
    super(1, new A251546());
  }
}
