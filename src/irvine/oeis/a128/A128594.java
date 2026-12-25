package irvine.oeis.a128;

import irvine.oeis.LambdaSequence;

/**
 * A128594 Column 2 of triangle A128592; a(n) = coefficient of q^(2n+6) in the q-analog of the odd double factorials (2n+5)!! for n&gt;=0.
 * @author Gregory Morse
 */
public class A128594 extends LambdaSequence {

  /** Construct the sequence. */
  public A128594() {
    super(0, n -> A128592.sample(Math.toIntExact(n + 3), true).coeff(2));
  }
}
