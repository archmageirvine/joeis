package irvine.oeis.a330;

import irvine.oeis.MultisetRelabeling;

/**
 * A330194 MM-number of the MM-normalization of the multiset of multisets with MM-number n.
 * @author Gregory Morse
 */
public class A330194 extends MultisetRelabeling {

  /** Construct the sequence. */
  public A330194() {
    super(Mode.MINIMUM, false, false);
  }
}
