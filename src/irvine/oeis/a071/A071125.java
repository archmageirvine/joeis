package irvine.oeis.a071;

import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A071125 Least starting number initiating cubefree but nonsquarefree chain of consecutive integers with length n {j,j+1,...,j+n-1}; i.e., start of n consecutive numbers in A067259.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A071125 extends FiniteSequence {

  /** Construct the sequence. */
  public A071125() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    // Every eight consecutive integers include a multiple of 8.
    for (int limit = 1024; size() < 7; limit *= 2) {
      final BitSet valid = new BitSet(limit);
      for (long p = 2; p * p < limit; p = prime.nextPrime(p)) {
        for (long k = p * p; k < limit; k += p * p) {
          valid.set((int) k);
        }
      }
      for (long p = 2; p * p * p < limit; p = prime.nextPrime(p)) {
        for (long k = p * p * p; k < limit; k += p * p * p) {
          valid.clear((int) k);
        }
      }
      for (int k = valid.nextSetBit(1); k >= 0; k = valid.nextSetBit(k + 1)) {
        while (valid.nextClearBit(k) - k > size()) {
          add(Z.valueOf(k));
        }
      }
    }
  }
}
