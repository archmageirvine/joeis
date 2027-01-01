package irvine.oeis.a402;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000010;
import irvine.oeis.a005.A005171;

/**
 * A402699 Number of numbers k in [1..n] such that gcd(n,k) is nonprime.
 * @author Sean A. Irvine
 */
public class A402699 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A402699() {
    super(1, new A000010(), 1, new A005171(), 1);
  }
}
