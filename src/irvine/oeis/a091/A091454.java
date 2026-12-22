package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A091454 Integers k such that 3*phi(k) &lt; k.
 * @author Gregory Morse
 */
public class A091454 extends FilterSequence {

  /** Construct the sequence. */
  public A091454() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).multiply(3).compareTo(n) < 0);
  }
}
