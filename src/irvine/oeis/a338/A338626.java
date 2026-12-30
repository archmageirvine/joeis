package irvine.oeis.a338;

import irvine.oeis.LongestRepeatedBinaryBlock;
import irvine.oeis.a000.A000002;

/**
 * A338626 a(n) is the least k such that the first k terms of the Kolakoski sequence (A000002) contain a length-n repeated block.
 * @author Gregory Morse
 */
public class A338626 extends LongestRepeatedBinaryBlock {

  /** Construct the sequence. */
  public A338626() {
    super(new A000002(), true);
  }
}
