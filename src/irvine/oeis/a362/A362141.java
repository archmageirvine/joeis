package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A362141 Nonprime numbers k whose arithmetic derivative k' (A003415) is a Fibonacci number (A000045).
 * @author Gregory Morse
 */
public class A362141 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A362141() {
    super(1, 1, n -> {
      if (Z.valueOf(n).isPrime()) {
        return false;
      }
      final Z d = Functions.ARD.z(n).square().multiply(5);
      return d.add(4).isSquare() || d.subtract(4).isSquare();
    });
  }
}
