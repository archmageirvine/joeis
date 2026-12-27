package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000003;
import irvine.oeis.a001.A001617;

/**
 * A276184 Numbers n such that A276183(n) = 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A276184 extends FiniteSequence {

  A276184(final int genus) {
    super(1, FINITE, new Z[0]);
    final A001617 curve = new A001617();
    final A000003 classes = new A000003();
    // For N = 4n, Dirichlet gives h(-N) = sqrt(N)*L(1,chi)/pi (n > 1).
    // The odd character vanishes on even arguments. Pairing k with N-k gives
    // L(1,chi) <= sum_{odd k<N/2} (pi/N)*cot(pi*k/N) <= 1 + log(2n)/2.
    // Using A001617 >= (n-5*sqrt(n)-8)/12 in A276183 gives the lower bound
    // (n-5*sqrt(n)+4)/24 - sqrt(n)*(1+log(2n)/2)/pi, increasing and > 3 at 4096.
    for (int n = 1; n < 4096; ++n) {
      final int g = curve.next().intValue();
      final int h = classes.next().intValue();
      final int r = n % 8 == 3 ? 4 : n % 8 == 7 ? 6 : 3;
      if (n > 1 && (n <= 4 ? genus == 0 : 6 * (1 + g) - r * h == 12 * genus)) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A276184() {
    this(1);
  }
}
