package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a060.A060715;

/**
 * A377338 Numbers k such that A060715(k), the number of prime numbers between k and 2k exclusive, divides k.
 * @author Gregory Morse
 */
public class A377338 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A377338() {
    super(1, 1, new A060715(), (k, v) -> !v.isZero() && Z.valueOf(k).mod(v).isZero());
  }
}
