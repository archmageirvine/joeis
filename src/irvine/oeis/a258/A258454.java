package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A258454 Numbers n such that phi(n) = 2*phi(n-2).
 * @author Gregory Morse
 */
public class A258454 extends FilterSequence {

  /** Construct the sequence. */
  public A258454() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).equals(Functions.PHI.z(n.subtract(2)).multiply(2)));
  }
}
