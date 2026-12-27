package irvine.oeis.a265;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a111.A111594;

/**
 * A265604 Triangle read by rows: The inverse Bell transform of the quartic factorial numbers (A007696).
 * @author Gregory Morse
 */
public class A265604 extends A111594 {

  protected A265604(final int m) {
    // The signed inverse of the integral of (1-m*x)^(-1/m) has derivative (1+(m-1)*x)^(1/(m-1)).
    super(0, new LambdaSequence(0, n -> Integers.SINGLETON.product(0, n - 1, j -> Z.valueOf(1 - (m - 1L) * j))));
  }

  /** Construct the sequence. */
  public A265604() {
    this(4);
  }
}
