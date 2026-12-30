package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A321391 Array read by antidiagonals: T(n,k) is the number of achiral rows of n colors using up to k colors.
 * @author Gregory Morse
 */
public class A321391 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A321391() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(n).pow((k + 1L) / 2));
  }
}
