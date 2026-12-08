package irvine.oeis.a187;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a135.A135080;

/**
 * A187119 G.f. A(x) satisfies: [x^(m+2)] A(F^m(x)) = 0 for m&gt;0 where F^m(x) denotes the m-th iteration of F(x) = x+x^2 with F^0(x)=x.
 * x+x^2 with F^0(x)=x.
 * @author Gregory Morse
 */
public class A187119 extends LambdaSequence {

  /** Construct the sequence. */
  public A187119() {
    super(2, new A135080().inverseDiagonal(2));
  }
}
