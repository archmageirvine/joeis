package irvine.oeis.a336;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a137.A137750;

/**
 * A336683 Sum of 2^k for all residues k found in the Fibonacci sequence mod n.
 * @author Gregory Morse
 */
public class A336683 extends LambdaSequence {

  /** Construct the sequence. */
  public A336683() {
    super(1, n -> {
      final BitSet seen = A137750.residues(Math.toIntExact(n), 0);
      Z res = Z.ZERO;
      for (int k = seen.nextSetBit(0); k >= 0; k = seen.nextSetBit(k + 1)) {
        res = res.setBit(k);
      }
      return res;
    });
  }
}
