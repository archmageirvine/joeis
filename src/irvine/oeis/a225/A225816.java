package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A225816 Square array A(n,k) = (k!)^n, n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A225816 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A225816() {
    super(0, 0, 0, -1, (n, k) -> Functions.FACTORIAL.z(k).pow(n));
  }
}
