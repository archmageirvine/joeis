package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a168.A168380;

/**
 * A138040 Atomic number of the 2nd transition metal (group 4) in the n-th row of the periodic system of elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138040 extends FiniteSequence {

  /** Construct the sequence. */
  public A138040() {
    super(4, FINITE, new Z[0]);
    // The following Janet row ends two places after group 18.
    final A168380 seq = new A168380();
    seq.skip(4);
    for (int n = 4; n <= 7; ++n) {
      add(seq.next().subtract(20 - 4));
    }
  }
}
