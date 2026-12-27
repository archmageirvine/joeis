package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a168.A168380;

/**
 * A099956 Atomic numbers of the alkaline earth metals.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099956 extends FiniteSequence {

  /** Construct the sequence. */
  public A099956() {
    super(1, FINITE, new Z[0]);
    final A168380 seq = new A168380();
    seq.next(); // Exclude helium
    for (int n = 2; n <= 7; ++n) {
      add(seq.next());
    }
  }
}
