package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.a054.A054039;

/**
 * A247794 a(n)^3 is the least cube to contain exactly n distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A247794 extends A054039 {

  /** Construct the sequence. */
  public A247794() {
    super(0, n -> Z.valueOf(n).pow(3));
  }
}
