package irvine.oeis.a270;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A270103 Array read by antidiagonals: T(n, k) is the sum of the integer part of the n-th roots of natural numbers less than k.
 * @author Gregory Morse
 */
public class A270103 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A270103() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(1, k, j -> Z.valueOf(j).root(n)));
  }
}
