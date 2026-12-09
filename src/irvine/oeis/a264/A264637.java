package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264637 Number of nX3 arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264637 extends LambdaSequence {

  /** Construct the sequence. */
  public A264637() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 3, 2, 4));
  }
}
