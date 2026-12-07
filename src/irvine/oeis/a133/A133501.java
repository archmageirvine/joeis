package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A133501 Number of steps for "powertrain" operation to converge when started at n.
 * @author Gregory Morse
 */
public class A133501 extends LambdaSequence {

  /** Construct the sequence. */
  public A133501() {
    super(0, n -> Z.valueOf(A133500.steps(Z.valueOf(n))));
  }
}
