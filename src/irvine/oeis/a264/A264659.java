package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264659 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 5.
 * nondecreasing modulo 5.
 * @author Gregory Morse
 */
public class A264659 extends LambdaArray {

  /** Construct the sequence. */
  public A264659() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 2, 5));
  }
}
