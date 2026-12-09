package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264692 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 5.
 * nondecreasing modulo 5.
 * @author Gregory Morse
 */
public class A264692 extends LambdaArray {

  /** Construct the sequence. */
  public A264692() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 3, 5));
  }
}
