package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360174 Triangle read by rows. T(n, k) = (k + 1) * abs(Stirling1(n, k)).
 * @author Gregory Morse
 */
public class A360174 extends LambdaTriangle {

  /** Construct the sequence. */
  public A360174() {
    super(0, (n, k) -> Functions.STIRLING1.z(n, k).abs().multiply(k + 1));
  }
}
