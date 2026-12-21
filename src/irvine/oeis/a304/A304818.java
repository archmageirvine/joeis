package irvine.oeis.a304;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304818 If n = Product_i p(y_i) where p(i) is the i-th prime number and y_i &lt;= y_j for i &lt; j, then a(n) = Sum_i y_i*i.
 * @author Gregory Morse
 */
public class A304818 extends LambdaSequence {

  /** Construct the sequence. */
  public A304818() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.positionWeighted(false).add(p.weight());
    });
  }
}
