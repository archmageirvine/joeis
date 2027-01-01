package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003285;

/**
 * A206587 Numbers k such that the periodic part of the continued fraction of sqrt(k) has even length.
 * @author Gregory Morse
 */
public class A206587 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A206587() {
    super(1, 1, new A003285(), Z::isEven);
  }
}
