package irvine.oeis.a357;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A357626
 * @author Gregory Morse
 */
public class A357626 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A357626() {
    super(1, p -> CompositionParts.signedSum(p, 3, true) == 0);
  }
}
