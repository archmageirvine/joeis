package irvine.oeis.a357;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A357628
 * @author Gregory Morse
 */
public class A357628 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A357628() {
    super(1, p -> CompositionParts.signedSum(p, 9, true) == 0);
  }
}
