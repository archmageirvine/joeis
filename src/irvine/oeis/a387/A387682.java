package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.a358.A358026;

/**
 * A387682 a(1) = 1, a(2) = 2, a(3) = 4; for n &gt; 3, a(n) is the smallest unused positive number that shares a factor with a(n-1) and a(n-2) if a(n-1) &gt; a(n-2), else it is coprime to a(n-1) and a(n-2) if a(n-1) &lt; a(n-2).
 * @author Gregory Morse
 */
public class A387682 extends A358026 {

  @Override
  protected Z third() {
    return Z.FOUR;
  }

  @Override
  protected Z select(final Z a, final Z b) {
    return a.compareTo(b) < 0 ? shareBoth(a, b) : coprime(a, b);
  }
}
