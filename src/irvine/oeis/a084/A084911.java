package irvine.oeis.a084;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A084911 Decimal expansion of linear asymptotic constant B in Sum_{k=1..n} 1/A000688(k) = ~B*n + ...
 * @author Gregory Morse
 */
public class A084911 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A084911() {
    super(0, SeriesEulerProduct.product(k -> new Q(1, Functions.PARTITIONS.z(k)).subtract(new Q(1, Functions.PARTITIONS.z(k - 1)))));
  }
}
