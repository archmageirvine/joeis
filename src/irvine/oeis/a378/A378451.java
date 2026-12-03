package irvine.oeis.a378;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.a119.A119347;

/**
 * A378451 Dirichlet inverse of A119347, where A119347(n) is the number of distinct sums of distinct divisors of n.
 * @author Gregory Morse
 */
public class A378451 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A378451() {
    super(new A119347());
  }
}
