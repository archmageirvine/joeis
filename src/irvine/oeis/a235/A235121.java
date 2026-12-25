package irvine.oeis.a235;

import irvine.oeis.recur.MatulaTreeRows;

/**
 * A235121 Irregular triangle read by rows: row n contains in increasing order the Matula numbers of the rooted trees that are isomorphic as trees to the rooted tree with Matula number n (n&gt;=1).
 * @author Gregory Morse
 */
public class A235121 extends MatulaTreeRows {

  /** Construct the sequence. */
  public A235121() {
    super(1, MatulaTreeRows::reroot);
  }
}
