package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.IndividuallyScaledExponential;

/**
 * A168405 E.g.f.: Sum_{n&gt;=0} arcsin(2^n*x)^n/n!.
 * @author Gregory Morse
 */
public class A168405 extends IndividuallyScaledExponential {

  /** Construct the sequence. */
  public A168405() {
    super(new LambdaSequence(k -> Functions.FACTORIAL.z(2 * k).divide(Functions.FACTORIAL.z(k).shiftLeft(k)).square()));
  }
}
