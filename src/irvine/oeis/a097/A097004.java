package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a096.A096859;

/**
 * A097004
 * @author Gregory Morse
 */
public class A097004 extends A096859 {

  /** Construct the sequence. */
  public A097004() {
    super(true);
  }

  @Override
  protected Z step(final Z x) {
    return Functions.SIGMA1.z(Functions.PHI.z(x));
  }
}
