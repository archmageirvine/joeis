package irvine.oeis.a380;

import irvine.oeis.InverseSequence;

/**
 * A380956 Position of first appearance of n in A380955 (sum of prime indices minus sum of distinct prime indices).
 * @author Gregory Morse
 */
public class A380956 extends InverseSequence {

  /** Construct the sequence. */
  public A380956() {
    super(0, 0, new A380955());
  }
}
