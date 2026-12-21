package irvine.oeis.a300;

import irvine.math.z.Z;

/**
 * A300865 Signed recurrence over binary enriched p-trees: a(n) = (-1)^(n-1) + Sum_{x + y = n, 0 &lt; x &lt;= y &lt; n} a(x) * a(y).
 * @author Gregory Morse
 */
public class A300865 extends A300443 {

  /** Construct the sequence. */
  public A300865() {
    super(1);
  }

  @Override
  protected Z leaf(final int n) {
    return (n & 1) == 0 ? Z.NEG_ONE : Z.ONE;
  }
}
