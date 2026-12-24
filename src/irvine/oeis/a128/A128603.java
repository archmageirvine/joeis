package irvine.oeis.a128;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a100.A100995;

/**
 * A128603 Numbers greater than 1 dividing p^6 for some prime p.
 * @author Gregory Morse
 */
public class A128603 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A128603() {
    super(1, 1, new A100995(), e -> e.signum() > 0 && e.intValueExact() <= 6);
  }
}
