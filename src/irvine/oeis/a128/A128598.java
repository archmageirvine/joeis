package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128598 Column 3 of triangle A128596; a(n) = coefficient of q^(3n+9) in the q-analog of the even double factorials (2n+6)!! for n&gt;=0.
 * @author Gregory Morse
 */
public class A128598 extends LambdaSequence {

  /** Construct the sequence. */
  public A128598() {
    super(0, n -> A128592.sample(Math.toIntExact(n + 3), false).coeff(3));
  }
}
