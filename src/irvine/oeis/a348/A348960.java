package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A348960 a(n) = floor(log_10(Pi*n!)).
 * @author Gregory Morse
 */
public class A348960 extends LambdaSequence {

  /** Construct the sequence. */
  public A348960() {
    super(0, n -> CR.PI.multiply(Functions.FACTORIAL.z(n)).log10().floor());
  }
}
