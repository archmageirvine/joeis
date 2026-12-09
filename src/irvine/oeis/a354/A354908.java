package irvine.oeis.a354;

import irvine.oeis.CompositionRunFilter;

/**
 * A354908 Numbers k such that the k-th composition in standard order (graded reverse-lexicographic, A066099) is collapsible.
 * @author Gregory Morse
 */
public class A354908 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A354908() {
    super(1, p -> collapsible(p));
  }
}
