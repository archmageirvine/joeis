package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a135.A135080;

/**
 * A187124 G.f. A(x) satisfies: [x^(n+3)] A(F^n(x)) = 0 for n&gt;0 where F^n(x) denotes the n-th iteration of F(x) = x+x^2 with F^0(x)=x.
 * x+x^2 with F^0(x)=x.
 * @author Gregory Morse
 */
public class A187124 extends LambdaSequence {

  /** Construct the sequence. */
  public A187124() {
    super(3, new A135080().inverseDiagonal(3));
  }
}
