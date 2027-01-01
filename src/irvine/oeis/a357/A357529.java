package irvine.oeis.a357;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A357529 Triangular numbers k such that 2*k cannot be expressed as a sum of two distinct triangular numbers.
 * @author Gregory Morse
 */
public class A357529 extends FilterSequence {

  /** Construct the sequence. */
  public A357529() {
    super(1, new A000217(), (k, n) -> {
      for (final Z p : Jaguar.factor(2L * k + 1).toZArray()) {
        if (p.mod(4) == 1) {
          return false;
        }
      }
      return true;
    });
  }
}
