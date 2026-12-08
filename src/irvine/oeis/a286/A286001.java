package irvine.oeis.a286;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A286001 A table of partitions into consecutive parts (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A286001 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A286001() {
    super(Mode.BLOCK);
  }
}
