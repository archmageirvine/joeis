package irvine.oeis.a309;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A309585 Numbers k with 4 zeros in a fundamental period of A000129 mod k.
 * @author Gregory Morse
 */
public class A309585 extends FilterSequence {

  /** Construct the sequence. */
  public A309585() {
    super(1, new A000027(), n -> QuadraticFibonacci.zeros(2, n).equals(Z.valueOf(4)));
  }
}
