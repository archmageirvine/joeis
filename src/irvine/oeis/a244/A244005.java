package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a099.A099955;
import irvine.oeis.a099.A099956;

/**
 * A244005 Atomic numbers of the pre-transition metals.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A244005 extends FiniteSequence {

  /** Construct the sequence. */
  public A244005() {
    super(1, FINITE, new Z[0]);
    final A099955 alkali = new A099955();
    final A099956 alkalineEarth = new A099956();
    alkali.next(); // Exclude hydrogen
    for (int n = 2; n <= 7; ++n) {
      add(alkali.next());
      add(alkalineEarth.next());
      if (n == 3) {
        add(Z.valueOf(13)); // Aluminium
      }
    }
  }
}
