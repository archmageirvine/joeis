package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264559 Number of nX3 arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 3.
 * nondecreasing modulo 3.
 * @author Gregory Morse
 */
public class A264559 extends LambdaSequence {

  /** Construct the sequence. */
  public A264559() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 3, 2, 3));
  }
}
