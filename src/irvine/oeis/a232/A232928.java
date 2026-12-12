package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A232928 a(n) is the smallest q such that the primes&lt;=q generate the multiplicative group modulo n.
 * @author Gregory Morse
 */
public class A232928 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A232928() {
    super(new A232927(), Functions.PRIME::z);
  }
}
