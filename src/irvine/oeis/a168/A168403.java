package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.IndividuallyScaledExponential;

/**
 * A168403 E.g.f.: Sum_{n&gt;=0} sin(2^n*x)^n/n!.
 * @author Gregory Morse
 */
public class A168403 extends IndividuallyScaledExponential {

  /** Construct the sequence. */
  public A168403() {
    super(new LambdaSequence(k -> (k & 1) == 0 ? Z.ONE : Z.NEG_ONE));
  }
}
