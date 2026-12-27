package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A371275 a(n) is the number of runs in the balanced ternary expansion of n.
 * @author Gregory Morse
 */
public class A371275 extends LambdaSequence {

  /** Construct the sequence. */
  public A371275() {
    super(0, n -> Z.valueOf(TernaryWord.runs(n)));
  }
}
