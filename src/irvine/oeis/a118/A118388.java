package irvine.oeis.a118;

import java.util.HashMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A118388 Least k such that T(k) includes the consecutive digits of n, where T(k) = k*(k+1)/2.
 * @author Gregory Morse
 */
public class A118388 extends Sequence0 {

  private final HashMap<String, Long> mFirst = new HashMap<>();
  private long mN = -1;
  private long mK = -1;

  @Override
  public Z next() {
    final String target = Long.toString(++mN);
    while (!mFirst.containsKey(target)) {
      final String s = Functions.TRIANGULAR.z(++mK).toString();
      for (int i = 0; i < s.length(); ++i) {
        for (int j = i + 1; j <= s.length(); ++j) {
          mFirst.putIfAbsent(s.substring(i, j), mK);
        }
      }
    }
    return Z.valueOf(mFirst.get(target));
  }
}
