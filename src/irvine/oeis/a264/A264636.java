package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264636 Number of nX2 arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264636 extends LambdaSequence {

  /** Construct the sequence. */
  public A264636() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 2, 2, 4));
  }
}
