package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A327853 Triangle read by rows, Sierpinski's gasket, A047999 * (0,1,2,3,4,...) diagonalized.
 * @author Gregory Morse
 */
public class A327853 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A327853() {
    super(1, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).mod(Z.TWO).multiply(k));
  }
}
