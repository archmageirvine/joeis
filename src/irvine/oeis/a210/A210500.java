package irvine.oeis.a210;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A210500 Number of even solutions to phi(k) = prime(n) - 1.
 * @author Gregory Morse
 */
public class A210500 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210500() {
    super(1, new A000040(), p -> Z.valueOf(InverseEuler.inversePhi(p.subtract(1)).stream().filter(Z::isEven).count()));
  }
}
