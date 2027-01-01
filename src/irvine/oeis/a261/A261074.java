package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A261074 Semiprimes whose prime factors are of equal binary length and which differ from each other in exactly two bit positions.
 * @author Gregory Morse
 */
public class A261074 extends Sequence1 {

  private final TreeSet<Z> mTerms = new TreeSet<>();
  private int mBits = 1;

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      final Z start = Z.ONE.shiftLeft(mBits++);
      for (Z p = Functions.NEXT_PRIME.z(start.subtract(1)); p.bitLength() == mBits; p = Functions.NEXT_PRIME.z(p)) {
        for (int i = 1; i < mBits - 1; ++i) {
          if (!p.testBit(i)) {
            for (int j = 0; j < i; ++j) {
              final Z q = p.xor(Z.ONE.shiftLeft(i).add(Z.ONE.shiftLeft(j)));
              if (q.isProbablePrime()) {
                mTerms.add(p.multiply(q));
              }
            }
          }
        }
      }
    }
    return mTerms.pollFirst();
  }
}
