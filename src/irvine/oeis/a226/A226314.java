package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A226314 Triangle read by rows: T(i,j) = j+(i-j)/gcd(i,j) (1&lt;=i&lt;=j).
 * @author Gregory Morse
 */
public class A226314 extends LambdaTriangle {

  /** Construct the sequence. */
  public A226314() {
    super(1, 1, 1, (j, i) -> Z.valueOf(j + (i - j) / Functions.GCD.i(i, j)));
  }
}
