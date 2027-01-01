package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A401919 a(n) = A276085(n) mod A007947(n), where A276085 is fully additive with a(p) = p#/p, and A007947 is squarefree kernel (rad).
 * @author Gregory Morse
 */
public class A401919 extends LambdaSequence {

  /** Construct the sequence. */
  public A401919() {
    super(1, n -> Functions.PRIMORIAL_BASE_LOG.z(n).mod(Functions.RAD.z(n)));
  }
}
