package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a085.A085392;

/**
 * A191615 a(1) = 1; a(n) is the smallest number such that a(n)-a(n-1) = A085392 (m), where A085392(m) is the largest noncomposite divisor &lt;m  of m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A191615 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param largest whether to choose the largest candidate
   */
  protected A191615(final boolean largest) {
    super(1, FINITE, Z.ONE);
    final A085392 seq = new A085392();
    int k = 1;
    while (true) {
      // The divisor is at most m/2, so m <= 2k.
      int best = 0;
      for (int m = k + 1; m <= 2 * k; ++m) {
        if (seq.a(m).intValueExact() == m - k) {
          best = m;
          if (!largest) {
            break;
          }
        }
      }
      if (best == 0) {
        return;
      }
      k = best;
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A191615() {
    this(false);
  }
}
