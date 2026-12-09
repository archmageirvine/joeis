package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264864 Number of 3Xn arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 6 and columns nondecreasing modulo 7.
 * nondecreasing modulo 7.
 * @author Gregory Morse
 */
public class A264864 extends LambdaSequence {

  /** Construct the sequence. */
  public A264864() {
    super(1, n -> ModuloOrderedArrays.count(3, Math.toIntExact(n), 6, 7));
  }
}
