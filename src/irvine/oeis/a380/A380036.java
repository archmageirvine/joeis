package irvine.oeis.a380;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380036 Smallest number which is not a triangular number mod n.
 * @author Gregory Morse
 */
public class A380036 extends LambdaSequence {

  /** Construct the sequence. */
  public A380036() {
    super(1, n -> {
      final BitSet seen = new BitSet();
      long t = 0;
      for (long k = 1; k <= 2 * n; ++k) {
        seen.set((int) t);
        t = (t + k) % n;
      }
      return Z.valueOf(seen.nextClearBit(0));
    });
  }
}
