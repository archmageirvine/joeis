package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A268865 Sequence connected with negabinary (A039724) - see comment.
 * @author Gregory Morse
 */
public class A268865 extends LambdaSequence {

  /** Construct the sequence. */
  public A268865() {
    super(0, n -> Z.valueOf(BalancedTernaryArithmetic.commonPrefix(n, false)));
  }
}
