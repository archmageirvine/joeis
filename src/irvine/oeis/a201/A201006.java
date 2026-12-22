package irvine.oeis.a201;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A201006 The Isis problem: Array a(i,j) (by antidiagonals) of differences between area and perimeter of rectangle with sides (i,j).
 * @author Gregory Morse
 */
public class A201006 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A201006() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(n).multiply(k).subtract(Z.TWO.multiply(n)).subtract(Z.TWO.multiply(k)));
  }
}
