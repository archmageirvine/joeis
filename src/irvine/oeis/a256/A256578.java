package irvine.oeis.a256;

import irvine.oeis.a032.A032742;
import irvine.oeis.a166.A166133;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A256578 Largest proper divisor of A166133(n).
 * @author Gregory Morse
 */
public class A256578 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A256578() {
    super(1, new A032742(), new A166133());
  }
}
