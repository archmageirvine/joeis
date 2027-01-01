package irvine.oeis.a100;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a085.A085013;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A100301 Primes resulting from A085013.
 * @author Gregory Morse
 */
public class A100301 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A100301() {
    super(1, new PartialProductSequence(new A085013().skip(1)), v -> v.add(2));
  }
}
