package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.a256.A256617;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A401377 Square numbers having exactly two distinct prime factors, which are also adjacent prime numbers.
 * @author Gregory Morse
 */
public class A401377 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A401377() {
    super(1, new A256617(), Z::square);
  }
}
