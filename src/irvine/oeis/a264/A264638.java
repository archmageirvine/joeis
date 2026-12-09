package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264638 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264638 extends LambdaArray {

  /** Construct the sequence. */
  public A264638() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 2, 4));
  }
}
