package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A264025 Number of ways to write n as x^2 + y*(2*y+1) + z*(z+1)/2 where x, y and z are nonnegative integers with z or z+1 prime.
 * @author Gregory Morse
 */
public class A264025 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A264025() {
    super(1, Z::square, k -> k.multiply(k.multiply2().add(1)), A264010::triangular);
  }
}
