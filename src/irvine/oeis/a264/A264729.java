package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264729 Number of 2Xn arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 4 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264729 extends LambdaSequence {

  /** Construct the sequence. */
  public A264729() {
    super(1, n -> ModuloOrderedArrays.count(2, Math.toIntExact(n), 4, 6));
  }
}
