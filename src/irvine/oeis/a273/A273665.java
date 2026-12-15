package irvine.oeis.a273;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a153.A153880;

/**
 * A273665
 * @author Gregory Morse
 */
public class A273665 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A273665() {
    super(0, new A153880().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
