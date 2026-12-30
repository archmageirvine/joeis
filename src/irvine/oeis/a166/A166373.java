package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A166373 Triangle read by rows for floor(j^2 / n) with n &gt;= 2 and  1&lt;=j&lt;n.
 * @author Gregory Morse
 */
public class A166373 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A166373() {
    super(2, 2, 1, (n, k) -> Z.valueOf((long) k * k / n));
  }
}
