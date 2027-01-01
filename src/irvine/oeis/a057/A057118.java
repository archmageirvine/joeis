package irvine.oeis.a057;

import irvine.oeis.InverseSequence;

/**
 * A057118 Signature-permutation of Catalan bijection that maps from depth-first to breadth-first encoding for the binary trees (as encoded by A014486).
 * @author Sean A. Irvine
 */
public class A057118 extends InverseSequence {

  /** Construct the sequence. */
  public A057118() {
    super(0, 0, new A057117(), 0);
  }
}
