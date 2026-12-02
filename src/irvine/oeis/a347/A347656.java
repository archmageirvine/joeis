package irvine.oeis.a347;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A347656 Number of partitions of n into at most 5 squarefree parts.
 * @author Gregory Morse
 */
public class A347656 extends FixedPartPartition {

  /** Construct the sequence. */
  public A347656() {
    super(0, new A005117(), 5, false, true);
  }
}
