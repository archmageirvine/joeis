package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264794 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 7.
 * nondecreasing modulo 7.
 * @author Gregory Morse
 */
public class A264794 extends LambdaArray {

  /** Construct the sequence. */
  public A264794() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 2, 7));
  }
}
