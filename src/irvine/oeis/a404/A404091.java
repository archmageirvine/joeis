package irvine.oeis.a404;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005101;

/**
 * A404091 allocated for Amiram Eldar.
 * @author Gregory Morse
 */
public class A404091 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A404091() {
    super(1, 1, new A005101(), Z::isOdd);
  }
}
