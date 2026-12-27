package irvine.oeis.a209;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A209258 The original Josephus problem: 41 soldiers are arranged in a ring, and every third man is killed by his neighbor, until only the last person remains, who would kill himself. Sequence shows soldier killing order.
 * @author Georg Fischer, Gregory Morse
 */
public class A209258 extends FiniteSequence {

  /** Construct the sequence. */
  public A209258() {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 41; ++k) {
      add(Z.valueOf(Josephus.eliminated(41, k, j -> 3)));
    }
  }
}
