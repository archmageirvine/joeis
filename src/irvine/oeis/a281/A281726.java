package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A281726 Triangular array read by rows: T(n,k) is the number of elements in an n X k matrix that will be assigned the same value whether the integers from 1 to n*k are assigned to elements in row-major order or column-major order.
 * @author Gregory Morse
 */
public class A281726 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A281726() {
    super(1, 1, 1, (n, k) -> Functions.GCD.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)).add(1));
  }
}
