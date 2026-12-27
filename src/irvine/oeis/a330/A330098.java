package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330098 Number of distinct multisets of multisets that can be obtained by permuting the vertices of the multiset of multisets with MM-number n.
 * @author Gregory Morse
 */
public class A330098 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330098() {
    super(Mode.COUNT, false, false);
  }
}
