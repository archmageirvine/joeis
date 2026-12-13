package irvine.oeis.a373;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A373955
 * @author Gregory Morse
 */
public class A373955 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A373955() {
    super(1, p -> CompositionParts.excessCompression(p) == 1);
  }
}
