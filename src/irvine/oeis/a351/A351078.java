package irvine.oeis.a351;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351078 First noncomposite number reached when iterating the map x -&gt; x', when starting from x = n, or 0 if no such number is ever reached. Here x' is the arithmetic derivative of x, A003415.
 * @author Gregory Morse
 */
public class A351078 extends LambdaSequence {

  /** Construct the sequence. */
  public A351078() {
    super(0, n -> new ArithmeticDerivativeOrbit(Z.valueOf(n)).firstNoncomposite());
  }
}
