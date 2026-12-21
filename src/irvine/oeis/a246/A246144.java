package irvine.oeis.a246;

import irvine.oeis.a000.A000002;
import irvine.oeis.transform.LimitBlockSequence;

/**
 * A246144 Limiting block extension of A000002 (Kolakoski sequence) with first term as initial block.
 * @author Gregory Morse
 */
public class A246144 extends LimitBlockSequence {

  /** Construct the sequence. */
  public A246144() {
    super(1, new A000002(), 0, 1, false, false);
  }
}
