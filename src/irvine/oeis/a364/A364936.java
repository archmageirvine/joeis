package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364936 a(n) = minimum number of variables with n possible states in a system such that its solution requires the processing of a transcomputational number of bits.
 * @author Gregory Morse
 */
public class A364936 extends LambdaSequence {

  /** Construct the sequence. */
  public A364936() {
    super(2, n -> Z.valueOf(Functions.FLOOR_LOG.i(Z.TEN.pow(93).subtract(1), Z.valueOf(n)) + 1));
  }
}
