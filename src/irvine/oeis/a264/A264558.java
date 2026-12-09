package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264558 Number of nX2 arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 3.
 * nondecreasing modulo 3.
 * @author Gregory Morse
 */
public class A264558 extends LambdaSequence {

  /** Construct the sequence. */
  public A264558() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 2, 2, 3));
  }
}
