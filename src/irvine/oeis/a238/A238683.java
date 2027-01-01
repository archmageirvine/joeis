package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A238683 Reduced numerators of integral of the Stirling numbers of first kind.
 * @author Gregory Morse
 */
public class A238683 extends LambdaTriangle {

  /** Construct the sequence. */
  public A238683() {
    super(0, (n, k) -> new Q(Functions.STIRLING1.z(n, k), k + 1).num());
  }
}
