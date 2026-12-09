package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264644 Number of 2Xn arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264644 extends LambdaSequence {

  /** Construct the sequence. */
  public A264644() {
    super(1, n -> ModuloOrderedArrays.count(2, Math.toIntExact(n), 3, 4));
  }
}
