package irvine.oeis.a199;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A199424 Index of first row in triangle A199333 containing n-th prime.
 * @author Gregory Morse
 */
public class A199424 extends Sequence1 {

  private final A199333 mTriangle = new A199333();
  private final Map<Z, Integer> mFirst = new HashMap<>();
  private int mN = -1;
  private int mIndex;

  @Override
  public Z next() {
    final Z prime = Functions.PRIME.z(++mIndex);
    while (!mFirst.containsKey(prime)) {
      ++mN;
      for (int k = 0; k <= mN; ++k) {
        mFirst.putIfAbsent(mTriangle.next(), mN);
      }
    }
    return Z.valueOf(mFirst.get(prime));
  }
}
