package irvine.oeis.a168;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.IndividuallyScaledExponential;

/**
 * A168406 E.g.f.: Sum_{n&gt;=0} arctan(2^n*x)^n/n!.
 * @author Gregory Morse
 */
public class A168406 extends IndividuallyScaledExponential {

  /** Construct the sequence. */
  public A168406() {
    super(new LambdaSequence(k -> Functions.FACTORIAL.z(2 * k).multiply((k & 1) == 0 ? 1 : -1)));
  }
}
