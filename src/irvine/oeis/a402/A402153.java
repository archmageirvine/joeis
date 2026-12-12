package irvine.oeis.a402;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionStatisticFilter;

/**
 * A402153
 * @author Gregory Morse
 */
public class A402153 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A402153() {
    super(1, p -> p.length > 0 && coversInterval(p, true) && !restrictedGrowth(CompositionParts.reverse(p)));
  }
}
