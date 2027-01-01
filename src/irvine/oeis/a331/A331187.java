package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a067.A067004;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331187 a(n) is n divided by the highest power of prime(A067004(n)) which divides it, where A067004 is the ordinal transform of number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A331187 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331187() {
    super(1, new A067004(), (n, k) -> {
      final Z p = Functions.PRIME.z(k);
      final Z t = Z.valueOf(n);
      return t.divide(p.pow(Functions.VALUATION.l(t, p)));
    });
  }
}
