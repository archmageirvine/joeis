package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264728 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 4 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264728 extends LambdaArray {

  /** Construct the sequence. */
  public A264728() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 4, 6));
  }
}
