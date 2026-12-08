package irvine.oeis.a252;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A252737 Row sums of irregular tables A005940, A163511, and A332977.
 * @author Gregory Morse
 */
public class A252737 extends Sequence0 {

  private final List<Z> mDiagonal = new ArrayList<>();

  @Override
  public Z next() {
    if (mDiagonal.isEmpty()) {
      mDiagonal.add(Z.ONE);
      return Z.ONE;
    }
    // At depth n, the words with k-1 zeros have one mandatory
    // factor p(k) and distribute the remaining n-k ones over k gaps.
    // h_(n-k)(p(1)..p(k)) occupies position k on the new diagonal.
    mDiagonal.add(Z.ZERO);
    Z total = Z.ZERO;
    for (int k = mDiagonal.size() - 1; k > 0; --k) {
      final Z p = Functions.PRIME.z(k);
      final Z entry = mDiagonal.get(k - 1).add(p.multiply(mDiagonal.get(k)));
      mDiagonal.set(k, entry);
      total = total.add(p.multiply(entry));
    }
    mDiagonal.set(0, Z.ZERO);
    return total;
  }
}
