package irvine.oeis.a198;

import irvine.oeis.recur.MatulaTreeRows;

/**
 * A198339 Irregular triangle read by rows: row n is the sequence of Matula numbers of the subtrees of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A198339 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A198339() {
    super(1, MatulaTreeRows::subtrees);
  }
}
