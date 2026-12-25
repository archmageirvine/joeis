package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A207670 Numbers that match polynomials with coefficients in {0,1,2} that are not irreducible modulo 3; complement of A207670.
 * @author Gregory Morse
 */
public class A207670 extends ComplementSequence {

  /** Construct the sequence. */
  public A207670() {
    super(1, Z.ONE, new A207669());
  }
}
