package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264643 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 3 and columns nondecreasing modulo 4.
 * nondecreasing modulo 4.
 * @author Gregory Morse
 */
public class A264643 extends LambdaArray {

  /** Construct the sequence. */
  public A264643() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 3, 4));
  }
}
