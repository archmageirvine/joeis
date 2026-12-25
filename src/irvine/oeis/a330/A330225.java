package irvine.oeis.a330;

import irvine.oeis.InverseSequence;
import irvine.oeis.a290.A290103;

/**
 * A330225 Position of first appearance of n in A290103 = LCM of prime indices.
 * @author Gregory Morse
 */
public class A330225 extends InverseSequence {
  /** Construct the sequence. */
  public A330225() {
    super(1, 1, new A290103());
  }
}
