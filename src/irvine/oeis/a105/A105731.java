package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A105731 Odd numbers k such that A105658(k) != k.
 * @author Gregory Morse
 */
public class A105731 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A105731() {
    super(1, 0, new A105658(), (k, v) -> (k & 1) == 1 && !v.equals(Z.valueOf(k)));
  }
}
