package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264640 Number of 3Xn arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264640 extends LambdaSequence {

  /** Construct the sequence. */
  public A264640() {
    super(1, n -> ModuloOrderedArrays.count(3, Math.toIntExact(n), 2, 4));
  }
}
