package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264860 Number of nX2 arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 6 and columns nondecreasing modulo 7.
 * nondecreasing modulo 7.
 * @author Gregory Morse
 */
public class A264860 extends LambdaSequence {

  /** Construct the sequence. */
  public A264860() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 2, 6, 7));
  }
}
