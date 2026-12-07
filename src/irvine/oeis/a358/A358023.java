package irvine.oeis.a358;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.a005.A005117;

/**
 * A358023 Number of partitions of n into at most 2 distinct squarefree parts.
 * @author Gregory Morse
 */
public class A358023 extends FixedPartPartition {

  /** Construct the sequence. */
  public A358023() {
    super(0, new A005117(), 2, true, true);
  }
}
