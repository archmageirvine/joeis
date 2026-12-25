package irvine.oeis.a140;

import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001057;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A140263 Permutation of nonnegative integers obtained by interleaving A117967 and A117968.
 * @author Gregory Morse
 */
public class A140263 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A140263() {
    super(0, new A001057(), BalancedTernaryCode::encode);
  }
}
