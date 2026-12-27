package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A292439 List of numbers k whose consecutive digits increase or decrease by d-1, where d is the number of digits in k.
 * @author Georg Fischer, Gregory Morse
 */
public class A292439 extends FiniteSequence {

  private void search(final long n, final int remaining, final int step) {
    if (remaining == 0) {
      add(Z.valueOf(n));
      return;
    }
    final long d = n % 10;
    if (d >= step) {
      search(n * 10 + d - step, remaining - 1, step);
    }
    if (d + step < 10) {
      search(n * 10 + d + step, remaining - 1, step);
    }
  }

  /** Construct the sequence. */
  public A292439() {
    super(1, FINITE, new Z[0]);
    add(Z.ZERO);
    for (int d = 1; d <= 10; ++d) {
      for (int n = 1; n <= 9; ++n) {
        search(n, d - 1, d - 1);
      }
    }
  }
}
