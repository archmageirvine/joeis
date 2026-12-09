package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264708 Number of nX3 arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264708 extends LambdaSequence {

  /** Construct the sequence. */
  public A264708() {
    super(1, n -> ModuloOrderedArrays.count(Math.toIntExact(n), 3, 3, 6));
  }
}
