package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A308340 Primes arising in A308334.
 * @author Gregory Morse
 */
public class A308340 extends Combiner {

  /** Construct the sequence. */
  public A308340() {
    super(1, new A308334(), new A308334().skip(1), Z::or);
  }
}
