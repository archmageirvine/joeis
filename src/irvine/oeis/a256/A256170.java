package irvine.oeis.a256;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A256170 Irregular triangle where the n-th row contains the binary representations of the factors of the member of GF(2)[x] whose binary representation is n.
 * @author Gregory Morse
 */
public class A256170 extends Sequence2 {

  private final Deque<Z> mFactors = new ArrayDeque<>();
  private Z mN = Z.ONE;

  @Override
  public Z next() {
    if (mFactors.isEmpty()) {
      mN = mN.add(1);
      for (final Map.Entry<Z, Integer> e : BinaryPolynomial.factor(mN).entrySet()) {
        for (int k = 0; k < e.getValue(); ++k) {
          mFactors.add(e.getKey());
        }
      }
    }
    return mFactors.remove();
  }
}
