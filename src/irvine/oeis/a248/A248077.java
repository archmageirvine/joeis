package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.a054.A054039;

/**
 * A248077 Least number k &gt; 0 such that k^k contains exactly n distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A248077 extends A054039 {

  /** Construct the sequence. */
  public A248077() {
    super(1, n -> Z.valueOf(n).pow(n));
  }
}
