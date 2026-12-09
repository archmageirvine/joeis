package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264711 Number of 3Xn arrays of permutations of 0..n*3-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264711 extends LambdaSequence {

  /** Construct the sequence. */
  public A264711() {
    super(1, n -> ModuloOrderedArrays.count(3, Math.toIntExact(n), 3, 6));
  }
}
