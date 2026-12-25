package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A159919 A square array of numbers, read by antidiagonals, called Sundaram's sieve.
 * @author Gregory Morse
 */
public class A159919 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A159919() {
    super(1, 1, 1, 1, (j, k) -> Z.TWO.multiply(j).multiply(k).add(j).add(k));
  }
}
