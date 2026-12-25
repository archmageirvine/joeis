package irvine.oeis.a198;

import irvine.oeis.recur.MatulaTreeRows;

/**
 * A198333 Irregular triangle read by rows: row n is the pruning partition of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198333 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A198333() {
    super(1, MatulaTreeRows::pruningPartition);
  }
}
