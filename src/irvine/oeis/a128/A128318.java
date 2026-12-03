package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128318 G.f.: A(x) = 1+x*(1+2x*(1+3x*(...(1+n*x*(...)^2)^2...)^2)^2)^2.
 * @author Gregory Morse
 */
public class A128318 extends LambdaSequence {

  /** Construct the sequence. */
  public A128318() {
    super(0, new A128570().row(0));
  }
}
