package irvine.oeis.a330;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001055;

/**
 * A330977 Numbers whose number of factorizations into factors &gt; 1 (A001055) is a power of 2.
 * @author Gregory Morse
 */
public class A330977 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A330977() {
    super(1, 1, new A001055(), t -> t.bitCount() == 1);
  }
}
