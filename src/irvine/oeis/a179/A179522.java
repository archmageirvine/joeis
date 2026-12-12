package irvine.oeis.a179;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a169.A169911;

/**
 * A179522
 * @author Gregory Morse
 */
public class A179522 extends IntersectionSequence {

  /** Construct the sequence. */
  public A179522() {
    super(new A000040(), new A169911());
  }
}
