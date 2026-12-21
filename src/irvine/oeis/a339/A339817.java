package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A339817 Squarefree numbers k &gt; 1 for which the 2-adic valuation of phi(k) does not exceed the 2-adic valuation of k-1.
 * @author Gregory Morse
 */
public class A339817 extends FilterSequence {

  /** Construct the sequence. */
  public A339817() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      Predicates.SQUARE_FREE.is(n) && (Functions.VALUATION.z(Functions.PHI.z(n), Z.valueOf(2))
        .compareTo(Functions.VALUATION.z(n.subtract(1), Z.valueOf(2))) <= 0));
  }
}
