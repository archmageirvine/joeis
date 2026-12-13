package irvine.oeis.a402;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionStatisticFilter;

/**
 * A402148
 * @author Gregory Morse
 */
public class A402148 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A402148() {
    super(1, p -> restrictedGrowth(CompositionParts.reverse(p)));
  }
}
