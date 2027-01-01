package irvine.oeis.a210;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210639 Nearest integer to (4/3)*Pi*n^(3/2).
 * @author Gregory Morse
 */
public class A210639 extends LambdaSequence {

  /** Construct the sequence. */
  public A210639() {
    super(0, n -> n == 0 ? Z.ZERO : CR.PI.multiply(CR.valueOf(n).sqrt()).multiply(n).multiply(4).divide(3).round());
  }
}
