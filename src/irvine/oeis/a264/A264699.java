package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264699 Number of 2Xn arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 4 and columns nondecreasing modulo 5.
 * nondecreasing modulo 5.
 * @author Gregory Morse
 */
public class A264699 extends LambdaSequence {

  /** Construct the sequence. */
  public A264699() {
    super(1, n -> ModuloOrderedArrays.count(2, Math.toIntExact(n), 4, 5));
  }
}
