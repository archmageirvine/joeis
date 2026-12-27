package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A333295 Triangle read by rows: T(m,n) = Sum_{1 &lt;= i &lt;= m, 1 &lt;= j &lt;= n, gcd{i,j}=1} 1, where m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A333295 extends LambdaTriangle {

  protected A333295(final int shift) {
    super(1, shift, shift, (n, k) -> Integers.SINGLETON.sum(1, k, d -> Functions.MOBIUS.z(d).multiply(n / d).multiply(k / d)));
  }

  /** Construct the sequence. */
  public A333295() {
    this(1);
  }
}
