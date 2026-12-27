package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A304254 Irregular triangle read by rows: row n lists divisors of n^2 in decreasing order.
 * @author Gregory Morse
 */
public class A304254 extends DivisorRows {

  /** Construct the sequence. */
  public A304254() {
    super(1, 1, n -> reverse(divisors(Z.valueOf(n).square())));
  }
}
