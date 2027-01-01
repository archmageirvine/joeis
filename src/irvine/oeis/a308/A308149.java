package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A308149 Positive integers with Collatz trajectories that do not include the number 5.
 * @author Gregory Morse
 */
public class A308149 extends FilterSequence {

  /** Construct the sequence. */
  public A308149() {
    super(1, new A000027(), n -> {
      Z x = n;
      while (!x.isOne()) {
        if (x.equals(Z.FIVE)) {
          return false;
        }
        x = Functions.COLLATZ.z(x);
      }
      return true;
    });
  }
}
