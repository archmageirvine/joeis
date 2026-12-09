package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264703 Number of nX3 arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264703 extends LambdaSequence {

  /** Construct the sequence. */
  public A264703() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 3, 2, 6));
  }
}
