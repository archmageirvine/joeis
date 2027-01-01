package irvine.oeis.a123;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A123757 a(0)=1. a(n) = sum of the earlier terms which are divisible by (the number of 1's in the binary representation of n).
 * @author Gregory Morse
 */
public class A123757 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int weight = Integer.bitCount(mTerms.size());
    Z sum = weight == 0 ? Z.ONE : Z.ZERO;
    for (final Z t : mTerms) {
      if (t.mod(weight) == 0) {
        sum = sum.add(t);
      }
    }
    mTerms.add(sum);
    return sum;
  }
}
