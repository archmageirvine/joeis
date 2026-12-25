package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A364843 Integers are repeated in runs of 1, 2, 3, ... Each new integer (following a run) is given the value of its sequence index value.
 * @author Gregory Morse
 */
public class A364843 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A364843() {
    super(1, 1, 1, (n, k) -> Functions.TRIANGULAR.z(n - 1L).add(1));
  }
}
