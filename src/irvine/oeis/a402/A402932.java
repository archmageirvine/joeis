package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a062.A062977;

/**
 * A402932 Numbers k such that A062977(k) divides k.
 * @author Gregory Morse
 */
public class A402932 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402932() {
    super(1, 1, new A062977(), (k, d) -> !d.isZero() && Z.valueOf(k).mod(d).isZero());
  }
}
