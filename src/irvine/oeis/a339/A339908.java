package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A339908 Odd squarefree numbers k &gt; 1 for which bigomega(phi(k)) &lt; bigomega(k-1), where bigomega gives the number of prime divisors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A339908 extends FilterSequence {

  /** Construct the sequence. */
  public A339908() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(3)), n ->
      Predicates.SQUARE_FREE.is(n) && (Functions.BIG_OMEGA.z(Functions.PHI.z(n))
        .compareTo(Functions.BIG_OMEGA.z(n.subtract(1))) < 0));
  }
}
