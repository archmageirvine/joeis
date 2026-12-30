package irvine.oeis.a375;

import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000961;
import irvine.util.Pair;

/**
 * A375270 Numbers of the form p^Fibonacci(2*k), where p is a prime and k &gt;= 0.
 * @author Gregory Morse
 */
public class A375270 extends Sequence1 {

  private final A000961 mPowers = new A000961();

  @Override
  public Z next() {
    while (true) {
      final Map.Entry<Z, Pair<Long, Long>> entry = mPowers.nextEntry();
      // An even-index Fibonacci number f satisfies 5f^2 + 4 = L^2.
      if (Z.valueOf(entry.getValue().right()).square().multiply(5).add(4).isSquare()) {
        return entry.getKey();
      }
    }
  }
}
