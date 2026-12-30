package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A362631 Lexicographically earliest infinite sequence of distinct positive integers with a(n) = n for n &lt;= 3, and for n &gt; 3  a(n) is the least novel multiple of the greatest prime divisor of a(n-2) which does not divide a(n-1).
 * @author Gregory Morse
 */
public class A362631 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A362631() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z r = Functions.RAD.z(i);
    final Z d = r.divide(r.gcd(j));
    return multiple(d.isOne() ? d : Functions.GPF.z(d));
  }
}
