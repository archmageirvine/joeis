package irvine.oeis.a264;

import irvine.oeis.ModuloOrderedArrays;
import irvine.oeis.triangle.LambdaArray;

/**
 * A264704 T(n,k)=Number of nXk arrays of permutations of 0..n*k-1 with rows nondecreasing modulo 2 and columns nondecreasing modulo 6.
 * nondecreasing modulo 6.
 * @author Gregory Morse
 */
public class A264704 extends LambdaArray {

  /** Construct the sequence. */
  public A264704() {
    super(1, 1, 1, -1, (n, k) -> ModuloOrderedArrays.count(n, k, 2, 6));
  }
}
