package irvine.oeis.a400;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a055.A055932;

/**
 * A400039 Cubefull numbers with a squarefree kernel that is a product of the smallest primes.
 * @author Sean A. Irvine
 */
public class A400039 extends FilterSequence {

  /** Construct the sequence. */
  public A400039() {
    super(1, new A055932(), Predicates.CUBEFUL::is);
  }
}
