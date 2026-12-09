package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264705 Number of 2Xn arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264705 extends LambdaSequence {

  /** Construct the sequence. */
  public A264705() {
    super(1, n -> ModuloOrderedArrays.count(2, Math.toIntExact(n), 2, 6));
  }
}
