package irvine.oeis.a353;

import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;

/**
 * A353393 Positive integers m &gt; 1 that are prime or whose prime shadow A181819(m) is a divisor of m that is already in the sequence.
 * @author Gregory Morse
 */
public class A353393 extends UnionSequence {

  /** Construct the sequence. */
  public A353393() {
    super(1, new A000040(), new A353389());
  }
}
