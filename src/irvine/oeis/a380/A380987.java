package irvine.oeis.a380;

import irvine.oeis.InverseSequence;
import irvine.oeis.a290.A290106;

/**
 * A380987 Position of first appearance of n in A290106 (product of prime indices divided by product of distinct prime indices).
 * @author Gregory Morse
 */
public class A380987 extends InverseSequence {

  /** Construct the sequence. */
  public A380987() {
    super(1, 1, new A290106());
  }
}
