package irvine.oeis.a174;

import irvine.oeis.a000.A000290;
import irvine.oeis.a034.A034706;
import irvine.oeis.memory.MemorySequence;

/**
 * A174069 Numbers that can be written as a sum of at least 2 squares of consecutive positive integers.
 * @author Gregory Morse
 */
public class A174069 extends A034706 {

  /** Construct the sequence. */
  public A174069() {
    super(2, MemorySequence.cachedSequence(new A000290().skip(1)));
  }
}
