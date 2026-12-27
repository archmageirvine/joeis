package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a100.A100631;

/**
 * A341344 a(n) = A100631(n, floor(n/2)).
 * @author Gregory Morse
 */
public class A341344 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A341344() {
    super(0, new A100631(), 0, n -> Z.valueOf(n * (n + 1L) / 2 + n / 2));
  }
}
