package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LcmSubsetCounts;

/**
 * A305566 Number of finite sets of relatively prime positive integers &gt; 1 with least common multiple n.
 * @author Gregory Morse
 */
public class A305566 extends LambdaSequence {

  /** Construct the sequence. */
  public A305566() {
    super(1, n -> n == 1 ? Z.ZERO : A305564.count(n).subtract(LcmSubsetCounts.lcmCount(Z.valueOf(n)).divide2()));
  }
}
