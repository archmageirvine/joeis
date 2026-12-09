package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264710 Number of 2Xn arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264710 extends LambdaSequence {

  /** Construct the sequence. */
  public A264710() {
    super(1, n -> ModuloOrderedArrays.count(2, Math.toIntExact(n), 3, 6));
  }
}
