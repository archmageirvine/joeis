package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a168.A168380;

/**
 * A099955 Atomic numbers in first column in the Mendeleyev periodic table of elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099955 extends FiniteSequence {

  /** Construct the sequence. */
  public A099955() {
    super(1, FINITE, new Z[0]);
    final A168380 seq = new A168380();
    for (int n = 1; n <= 7; ++n) {
      add(seq.next().subtract(1));
    }
  }
}
