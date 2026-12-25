package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A279211 Fill an array by antidiagonals upwards; in the n-th cell, enter the number of earlier cells that can be seen from that cell.
 * @author Gregory Morse
 */
public class A279211 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A279211() {
    super(0, 0, 0, 1, (i, j) -> Z.TWO.multiply(j).add(i).add(Z.valueOf(i).min(Z.valueOf(j))));
  }
}
