package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A134862 Wythoff ABB numbers.
 * @author Gregory Morse
 */
public class A134862 extends LambdaSequence {

  /** Construct the sequence. */
  public A134862() {
    super(1, n ->
      new Q(Functions.SQRT.z(Z.valueOf(n).square().multiply(5)).add(n), Z.ONE.shiftLeft(1)).floor()
        .multiply(5).add(Z.THREE.multiply(n)));
  }
}
