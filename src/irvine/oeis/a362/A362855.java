package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A362855 a(n) = n for n &lt;= 3; for n &gt; 3, a(n) is the least novel multiple of k, the product of all distinct prime factors of a(n-2) that do not divide a(n-1).
 * @author Gregory Morse
 */
public class A362855 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A362855() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z r = Functions.RAD.z(i);
    return multiple(r.divide(r.gcd(j)));
  }
}
