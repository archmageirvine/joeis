package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089086 Greatest common divisor of n^2-5 and n^2+5.
 * @author Gregory Morse
 */
public class A089086 extends LambdaSequence {

  /** Construct the sequence. */
  public A089086() {
    super(0, n -> Functions.GCD.z(Z.valueOf(n).square().subtract(5), Z.valueOf(n).square().add(5)));
  }
}
