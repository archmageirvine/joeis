package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116883 A number k is included iff (highest odd divisor of k)^2 &gt;= k.
 * @author Gregory Morse
 */
public class A116883 extends FilterSequence {

  /** Construct the sequence. */
  public A116883() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(n).compareTo(new Q(Z.valueOf(4)).pow(Functions.VALUATION.z(n,
        Z.valueOf(2)).longValueExact())) >= 0);
  }
}
