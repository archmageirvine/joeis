package irvine.oeis.a309;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A309592 Numbers k with 2 zeros in a fundamental period of A006190 mod k.
 * @author Gregory Morse
 */
public class A309592 extends FilterSequence {

  /** Construct the sequence. */
  public A309592() {
    super(1, new A000027(), n -> QuadraticFibonacci.zeros(3, n).equals(Z.valueOf(2)));
  }
}
