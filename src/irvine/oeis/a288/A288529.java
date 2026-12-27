package irvine.oeis.a288;

import irvine.oeis.a109.A109814;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A288529 a(n) is the minimum number of rows from the table described in A286000 that are required to represent the partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A288529 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A288529() {
    super(1, new A109814(), (n, k) -> k.add(n - 1L));
  }
}
