package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a055.A055075;

/**
 * A337138 Numbers that cannot be written as the sum of 5 or less squares of composite numbers, allowing repetitions (complement of A055075).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A337138 extends FiniteSequence {

  /** Construct the sequence. */
  public A337138() {
    super(1, FINITE, new int[0]);
    // A055075 has exactly 256 exceptions among the positive integers.
    final ComplementSequence seq = new ComplementSequence(Z.ONE, new A055075());
    for (int k = 0; k < 256; ++k) {
      add(seq.next());
    }
  }
}
