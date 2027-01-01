package irvine.oeis.a351;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351079 a(n) is the largest term encountered on the path from n to 0 when iterating the map x -&gt; x', or 0 if 0 cannot be reached from n (or if n is 0). Here x' is the arithmetic derivative of x, A003415.
 * @author Gregory Morse
 */
public class A351079 extends LambdaSequence {

  /** Construct the sequence. */
  public A351079() {
    super(0, n -> new ArithmeticDerivativeOrbit(Z.valueOf(n)).maximum());
  }
}
