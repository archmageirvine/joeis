package irvine.oeis.a256;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.triangle.LambdaTable;

/**
 * A256311 Number T(n,k) of length 3n words such that all letters of the k-ary alphabet occur at least once and are introduced in ascending order and which can be built by repeatedly inserting triples of identical letters into the initially empty word; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A256311 extends LambdaTable {

  /** Construct the sequence. */
  public A256311() {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> BlockInsertionWords.ascending(n, k, 3));
  }
}
