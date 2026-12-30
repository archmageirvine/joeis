package irvine.oeis.a308;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.a214.A214028;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A308947 a(n) = A000129(A214028(n)+1) mod n.
 * @author Gregory Morse
 */
public class A308947 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A308947() {
    super(1, new A214028(), (n, k) -> QuadraticFibonacci.residue(2, k.add(1), Z.valueOf(n)));
  }
}
