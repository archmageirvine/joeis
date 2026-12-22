package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A181434 First column in matrix inverse of a mixed convolution of A052542.
 * @author Gregory Morse
 */
public class A181434 extends LambdaSequence {

  /** Construct the sequence. */
  public A181434() {
    super(1, n -> Z.valueOf(n).equals(Z.TWO) ? Z.valueOf(-3) : Functions.MOBIUS.z(n));
  }
}
