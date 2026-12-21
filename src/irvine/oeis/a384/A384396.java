package irvine.oeis.a384;

import irvine.oeis.InverseSequence;

/**
 * A384396 Position of first appearance of n in A384389 (proper choices of disjoint strict partitions of each prime index).
 * @author Gregory Morse
 */
public class A384396 extends InverseSequence {

  /** Construct the sequence. */
  public A384396() {
    super(0, 0, new A384389());
  }
}
