package irvine.oeis.a373;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A373955 Numbers k such that the k-th integer composition in standard order contains two adjacent ones and no other runs.
 * @author Gregory Morse
 */
public class A373955 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A373955() {
    super(1, p -> CompositionParts.excessCompression(p) == 1);
  }
}
