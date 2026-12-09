package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264707 Number of nX2 arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264707 extends LambdaSequence {

  /** Construct the sequence. */
  public A264707() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 2, 3, 6));
  }
}
