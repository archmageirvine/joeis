package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A091495 Odd squarefree numbers k such that k/phi(k) &gt; 2, where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A091495 extends FilterSequence {

  /** Construct the sequence. */
  public A091495() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      Predicates.SQUARE_FREE.is(n) && (new Q(n, Functions.PHI.z(n)).compareTo(new Q(Z.valueOf(2))) > 0));
  }
}
