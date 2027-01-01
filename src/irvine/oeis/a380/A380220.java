package irvine.oeis.a380;

import irvine.oeis.InverseSequence;
import irvine.oeis.a325.A325036;

/**
 * A380220 Least positive integer whose prime indices satisfy (product) - (sum) = n. Position of first appearance of n in A325036.
 * @author Gregory Morse
 */
public class A380220 extends InverseSequence {

  /** Construct the sequence. */
  public A380220() {
    super(0, 0, new A325036(), 1);
  }
}
