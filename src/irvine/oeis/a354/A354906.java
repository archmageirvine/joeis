package irvine.oeis.a354;

import irvine.oeis.InverseSequence;

/**
 * A354906 Position of first appearance of n in A354579 = Number of distinct run-lengths of standard compositions.
 * @author Gregory Morse
 */
public class A354906 extends InverseSequence {

  /** Construct the sequence. */
  public A354906() {
    super(0, 0, new A354579());
  }
}
