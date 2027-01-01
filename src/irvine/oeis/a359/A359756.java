package irvine.oeis.a359;

import irvine.oeis.InverseSequence;
import irvine.oeis.a124.A124757;

/**
 * A359756 First position of n in the sequence of zero-based weighted sums of standard compositions (A124757), if we start with position 0.
 * @author Gregory Morse
 */
public class A359756 extends InverseSequence {

  /** Construct the sequence. */
  public A359756() {
    super(0, 0, new A124757());
  }
}
