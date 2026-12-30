package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.a049.A049820;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A322974 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(1) = 0, f(2) = 1, f(n) = 3 if A009191(n) == 1 and f(n) = A049820(n) for all other numbers &gt; 2.
 * @author Gregory Morse
 */
public class A322974 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322974() {
    super(1, new SimpleTransformSequence(1, new A049820(), (n, x) -> n <= 2 ? Z.valueOf(n - 1) : x.gcd(Z.valueOf(n)).isOne() ? Z.THREE : x));
  }
}
