package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.oeis.MultiplicativeSequence;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366787 a(n) = A366789(A163511(n)).
 * @author Gregory Morse
 */
public class A366787 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366787() {
    super(0, new A163511(), new MultiplicativeSequence(1, (p, e) -> Functions.PRIME_PI.z(p).makeOdd().pow(e))::a);
  }
}
