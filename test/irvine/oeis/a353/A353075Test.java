package irvine.oeis.a353;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the initial choices directly by greatest common divisors.
 * @author Gregory Morse
 */
public class A353075Test extends TestCase {

  public void testLeast() {
    final A353075 seq = new A353075();
    final Set<Z> used = new HashSet<>();
    Z x = seq.next();
    Z y = seq.next();
    used.add(x);
    used.add(y);
    for (int i = 3; i <= 10; ++i) {
      final Z t = x.multiply(y).add(x.subtract(y).abs());
      Z k = Z.ONE;
      while (used.contains(k) || k.gcd(t).equals(Z.ONE)) {
        k = k.add(1);
      }
      assertEquals(k, seq.next());
      used.add(k);
      x = y;
      y = k;
    }
  }
}
