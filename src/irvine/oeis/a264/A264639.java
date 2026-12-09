package irvine.oeis.a264;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModuloOrderedArrays;

/**
 * A264639 Number of 2 X n arrays of permutations of 0..n*2-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264639 extends LambdaSequence {

  /** Construct the sequence. */
  public A264639() {
    super(1, n -> ModuloOrderedArrays.count(2, Math.toIntExact(n), 2, 4));
  }
}
