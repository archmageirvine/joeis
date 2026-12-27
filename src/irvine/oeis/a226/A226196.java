package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A226196 Triangular numbers which are an average of four consecutive primes.
 * @author Gregory Morse
 */
public class A226196 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A226196() {
    super(1, new A226153(), t -> Functions.TRIANGULAR.z(t));
  }
}
