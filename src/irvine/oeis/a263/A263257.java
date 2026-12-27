package irvine.oeis.a263;

import irvine.oeis.InverseSequence;

/**
 * A263257 a(n) = least number with distance n to the infinite trunk (A259934) of the tree defined by edge-relation A049820(child) = parent.
 * @author Gregory Morse
 */
public class A263257 extends InverseSequence {

  /** Construct the sequence. */
  public A263257() {
    super(0, 0, new A263254(), 0);
  }
}
