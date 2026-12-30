package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A379263 a(n) = n for 1 &lt;= n &lt;= 3. For n &gt;3 a(n) is the smallest positive integer not already in the sequence which is prime to a(n-3) but not to a(n-2)*a(n-1).
 * @author Gregory Morse
 */
public class A379263 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A379263() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    Z t = multiple(Z.ONE);
    final Z product = i.multiply(j);
    while (used(t) || !h.gcd(t).isOne() || product.gcd(t).isOne()) {
      t = t.add(1);
    }
    return t;
  }
}
