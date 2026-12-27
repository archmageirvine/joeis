package irvine.oeis.a330;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A330153 Nearest integer to the product of all integer roots of n from the second to the n-th.
 * @author Gregory Morse
 */
public class A330153 extends LambdaSequence {

  /** Construct the sequence. */
  public A330153() {
    super(1, n -> CR.valueOf(n).pow(Functions.HARMONIC.q(n).subtract(Q.ONE)).round());
  }
}
