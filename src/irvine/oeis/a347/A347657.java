package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A347657 Number of partitions of n into at most 6 squarefree parts.
 * @author Gregory Morse
 */
public class A347657 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347657() {
    super(0, new A005117(), 6, false, true);
  }
}
