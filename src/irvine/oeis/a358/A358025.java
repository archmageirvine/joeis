package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A358025 Number of partitions of n into at most 4 distinct squarefree parts.
 * @author Gregory Morse
 */
public class A358025 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358025() {
    super(0, new A005117(), 4, true, true);
  }
}
