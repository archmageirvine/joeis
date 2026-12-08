package irvine.oeis.a151;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A151967 Iterate the Kaprekar map of A151949 starting at the n-digit number 100...01; sequence gives the lowest number in the resulting cycle.
 * number in the resulting cycle.
 * @author Gregory Morse
 */
public class A151967 extends LambdaSequence {

  /** Construct the sequence. */
  public A151967() {
    super(2, n -> KaprekarMap.minimum(10, Z.TEN.pow(n - 1).add(1)));
  }
}
