package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a133.A133500;

/**
 * A287877 Start with n and repeatedly apply the powertrain map x -&gt; A133500(x); a(n) is the fixed point that is eventually reached, or -1 if the trajectory never reaches a fixed point.
 * eventually reached, or -1 if the trajectory never reaches a fixed point.
 * @author Gregory Morse
 */
public class A287877 extends LambdaSequence {

  /** Construct the sequence. */
  public A287877() {
    super(1, n -> A133500.fixedPoint(Z.valueOf(n)));
  }
}
