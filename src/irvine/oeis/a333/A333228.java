package irvine.oeis.a333;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A333228
 * @author Gregory Morse
 */
public class A333228 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A333228() {
    super(1, p -> CompositionParts.coprimeDistinct(p, false));
  }
}
