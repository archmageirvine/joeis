package irvine.oeis.a400;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a005.A005171;

/**
 * A400056 Number of ways to write n = x*y with 1 &lt;= x &lt;= n, 1 &lt;= y &lt;= n, where neither x nor y is prime.
 * @author Sean A. Irvine
 */
public class A400056 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A400056() {
    super(new A005171(), 1);
  }
}
