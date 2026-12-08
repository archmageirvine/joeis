package irvine.oeis.a349;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a347.A347113;

/**
 * A349412 Positions of prime j = A347113(i)+1.
 * @author Gregory Morse
 */
public class A349412 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349412() {
    super(1, 1, new A347113(), k -> k.add(1).isProbablePrime());
  }
}
