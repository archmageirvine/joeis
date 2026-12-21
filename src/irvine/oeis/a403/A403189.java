package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005059;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403189 Greatest prime factor of (5^n - 3^n)/2.
 * @author Gregory Morse
 */
public class A403189 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403189() {
    super(2, new A005059().skip(2), v -> Functions.GPF.z(v));
  }
}
