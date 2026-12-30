package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A363444 a(n) = n for n &lt;= 3; for n &gt; 3, a(n) is the smallest positive number that has not yet appeared that includes as factors the distinct prime factors of a(n-2) and a(n-1) that are not shared between a(n-2) and a(n-1).
 * @author Gregory Morse
 */
public class A363444 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A363444() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z a = Functions.RAD.z(i);
    final Z b = Functions.RAD.z(j);
    return multiple(a.multiply(b).divide(a.gcd(b).square()));
  }
}
