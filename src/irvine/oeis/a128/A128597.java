package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128597 Column 2 of triangle A128596; a(n) = coefficient of q^(2n+4) in the q-analog of the even double factorials (2n+4)!! for n&gt;=0.
 * @author Gregory Morse
 */
public class A128597 extends LambdaSequence {

  /** Construct the sequence. */
  public A128597() {
    super(0, n -> A128592.sample(Math.toIntExact(n + 2), false).coeff(2));
  }
}
