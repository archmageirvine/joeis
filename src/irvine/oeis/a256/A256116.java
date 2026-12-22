package irvine.oeis.a256;

import irvine.oeis.BlockInsertionWords;
import irvine.oeis.triangle.LambdaTable;

/**
 * A256116 Number T(n,k) of length 2n k-ary words, either empty or beginning with the first letter of the alphabet and using each letter at least once, that can be built by repeatedly inserting doublets into the initially empty word; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A256116 extends LambdaTable {

  /** Construct the sequence. */
  public A256116() {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> BlockInsertionWords.startingWithFirstUsingAll(n, k,
            2));
  }
}
