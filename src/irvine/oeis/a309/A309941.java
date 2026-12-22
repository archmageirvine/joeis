package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309941 Number of prime factors of n^n - 1, counted with multiplicity.
 * @author Gregory Morse
 */
public class A309941 extends LambdaSequence {

  /** Construct the sequence. */
  public A309941() {
    super(2, n -> Functions.BIG_OMEGA.z(Z.valueOf(n).pow(n).subtract(1)));
  }
}
