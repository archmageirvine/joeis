package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A347655 Number of partitions of n into at most 4 squarefree parts.
 * @author Gregory Morse
 */
public class A347655 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347655() {
    super(0, new A005117(), 4, false, true);
  }
}
