package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264829 Number of nX2 arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 4 and columns nondecreasing modulo 7.
 * nondecreasing modulo 7.
 * @author Gregory Morse
 */
public class A264829 extends LambdaSequence {

  /** Construct the sequence. */
  public A264829() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 2, 4, 7));
  }
}
