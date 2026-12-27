package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A308287 Length 20 arithmetic progression of primes (PAP-20).
 * @author Georg Fischer, Gregory Morse
 */
public class A308287 extends FiniteSequence {

  /** Construct the sequence. */
  public A308287() {
    super(0, FINITE, new Z[0]);
    final Z step = Functions.PRIMORIAL.z(23).multiply(123435760);
    for (int n = 0; n < 20; ++n) {
      add(step.multiply(n).add(185786062728816307L));
    }
  }
}
