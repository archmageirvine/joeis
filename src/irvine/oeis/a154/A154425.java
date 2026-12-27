package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a142.A142458;

/**
 * A154425 a(n) = A142458(n, 1 + floor(n/2)).
 * @author Gregory Morse
 */
public class A154425 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A154425() {
    super(1, new A142458(), 1, n -> Z.valueOf(n * (n - 1L) / 2 + n / 2 + 1));
  }
}
