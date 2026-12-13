package irvine.oeis.a388;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388986 Numbers k such that {sum of unitary divisors of k} plus {sum of squarefree divisors of k} is less than 2*k.
 * @author Gregory Morse
 */
public class A388986 extends FilterSequence {

  /** Construct the sequence. */
  public A388986() {
    super(1, new A000027(), n -> EulerianDivisorSums.averageExcess(n).signum() < 0);
  }
}
