package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.a334.A334468;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A333518 a(n) = A000720(A006530(A334468(n))).
 * @author Gregory Morse
 */
public class A333518 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A333518() {
    super(1, new A334468(), k -> Functions.PRIME_PI.z(Functions.GPF.z(k)));
  }
}
