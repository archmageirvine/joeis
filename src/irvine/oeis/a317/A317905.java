package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.a067.A067251;
import irvine.oeis.a386.A386005;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A317905 Convergence speed of m^^m, where m = A067251(n) and n &gt;= 2. a(n) = f(m, m) - f(m, m - 1), where f(x, y) corresponds to the maximum value of k, such that x^^y == x^^(y + 1) (mod 10^k).
 * @author Gregory Morse
 */
public class A317905 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A317905() {
    super(2, new A067251().skip(), b -> {
      final long m = b.longValueExact();
      return Z.valueOf(A386005.stable(m, m) - A386005.stable(m, m - 1));
    });
  }
}
