package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.a084.A084559;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341717 a(n) = smallest m &gt;= n such that the decimal concatenation n||n+1||n+2||...||m is prime, or -1 if no such prime exists.
 * @author Gregory Morse
 */
public class A341717 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A341717() {
    super(2, new A084559(), (n, v) -> Z.valueOf(n).isProbablePrime() ? Z.valueOf(n) : v);
  }
}
