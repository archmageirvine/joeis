package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A260375 Numbers k such that A260374(k) is a perfect square.
 * @author Gregory Morse
 */
public class A260375 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260375() {
    super(1, 0, new A260374(), Z::isSquare);
  }
}
