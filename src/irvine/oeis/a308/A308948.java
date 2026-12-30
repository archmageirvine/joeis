package irvine.oeis.a308;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.a322.A322907;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A308948 a(n) = A006190(A322907(n)+1) mod n.
 * @author Gregory Morse
 */
public class A308948 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A308948() {
    super(1, new A322907(), (n, k) -> QuadraticFibonacci.residue(3, k.add(1), Z.valueOf(n)));
  }
}
