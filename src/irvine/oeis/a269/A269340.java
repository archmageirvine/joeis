package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A269340 A second sequence (see A268865) connected with negabinary expansions (cf. A039724) - see comments.
 * @author Gregory Morse
 */
public class A269340 extends LambdaSequence {

  /** Construct the sequence. */
  public A269340() {
    super(0, n -> Z.valueOf(BalancedTernaryArithmetic.commonPrefix(n, true)));
  }
}
