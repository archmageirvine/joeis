package irvine.oeis.a227;

import irvine.oeis.InverseSequence;
import irvine.oeis.a070.A070965;

/**
 * A227953 Smallest m such that A070965(m) = n.
 * @author Gregory Morse
 */
public class A227953 extends InverseSequence {

  /** Construct the sequence. */
  public A227953() {
    super(0, 0, new A070965(), 1);
  }
}
