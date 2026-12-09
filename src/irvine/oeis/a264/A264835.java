package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264835 Number of nX2 arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 5 and columns nondecreasing modulo 7.
 * nondecreasing modulo 7.
 * @author Gregory Morse
 */
public class A264835 extends LambdaSequence {

  /** Construct the sequence. */
  public A264835() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 2, 5, 7));
  }
}
